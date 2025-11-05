package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Lookup.ProviderErrorCode;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;

@Repository
public interface ProviderErrorCodeRepository extends JpaRepository<ProviderErrorCode, Long> {
    Optional<ProviderErrorCode> findByProviderAndProviderErrorCode(PaymentProvider provider, String providerErrorCode);

    List<ProviderErrorCode> findByProvider(PaymentProvider provider);

    List<ProviderErrorCode> findByErrorCategory(ProviderErrorCode.ErrorCategory category);
}
