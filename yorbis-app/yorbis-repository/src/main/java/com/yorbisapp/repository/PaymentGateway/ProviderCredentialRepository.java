package com.yorbisapp.repository.PaymentGateway;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import com.yorbisapp.entity.PaymentGateway.ProviderCredential;

@Repository
public interface ProviderCredentialRepository extends JpaRepository<ProviderCredential, Long> {
    List<ProviderCredential> findByProvider(PaymentProvider provider);

    Optional<ProviderCredential> findByProviderAndCredentialTypeAndCredentialName(
            PaymentProvider provider, ProviderCredential.CredentialType type, String name);

    List<ProviderCredential> findByProviderAndIsActiveTrue(PaymentProvider provider);

    @Query("SELECT pc FROM ProviderCredential pc WHERE pc.expiryDate <= :expiryDate AND pc.isActive = true")
    List<ProviderCredential> findExpiringCredentials(@Param("expiryDate") LocalDateTime expiryDate);
}