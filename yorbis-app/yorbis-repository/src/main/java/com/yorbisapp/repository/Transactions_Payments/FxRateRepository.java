package com.yorbisapp.repository.Transactions_Payments;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import com.yorbisapp.entity.Transaction_Payments.FxRate;


@Repository
public interface FxRateRepository extends JpaRepository<FxRate, Long> {
    List<FxRate> findByProvider(PaymentProvider provider);

    Optional<FxRate> findTopByProviderAndFromCurrencyAndToCurrencyOrderByRateTimestampDesc(
            PaymentProvider provider, String fromCurrency, String toCurrency);

    @Query("SELECT fr FROM FxRate fr WHERE fr.provider.providerId = :providerId AND fr.rateTimestamp >= :since")
    List<FxRate> findRecentRates(@Param("providerId") Long providerId, @Param("since") LocalDateTime since);
}
