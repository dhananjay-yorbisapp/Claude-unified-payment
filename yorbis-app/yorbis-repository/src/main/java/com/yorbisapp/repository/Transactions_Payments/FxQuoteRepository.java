package com.yorbisapp.repository.Transactions_Payments;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Transaction_Payments.FxQuote;


@Repository
public interface FxQuoteRepository extends JpaRepository<FxQuote, Long> {
    Optional<FxQuote> findByQuoteGuid(String quoteGuid);

    Optional<FxQuote> findByQuoteReference(String quoteReference);

    List<FxQuote> findByCustomer(User customer);

    List<FxQuote> findByQuoteStatus(FxQuote.QuoteStatus status);

    @Query("SELECT fq FROM FxQuote fq WHERE fq.quoteStatus = 'ACTIVE' AND fq.expiresAt <= :expiryDate")
    List<FxQuote> findExpiredQuotes(@Param("expiryDate") LocalDateTime expiryDate);
}
