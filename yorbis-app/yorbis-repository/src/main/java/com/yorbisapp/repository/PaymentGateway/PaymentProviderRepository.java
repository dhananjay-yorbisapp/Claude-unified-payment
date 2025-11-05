package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;


@Repository
public interface PaymentProviderRepository extends JpaRepository<PaymentProvider, Long> {
    Optional<PaymentProvider> findByProviderCode(String providerCode);

    List<PaymentProvider> findByIsActiveTrue();

    List<PaymentProvider> findByIsProductionTrue();

    @Query("SELECT p FROM PaymentProvider p WHERE p.isActive = true AND p.isProduction = :isProduction")
    List<PaymentProvider> findActiveProviders(@Param("isProduction") boolean isProduction);
}
