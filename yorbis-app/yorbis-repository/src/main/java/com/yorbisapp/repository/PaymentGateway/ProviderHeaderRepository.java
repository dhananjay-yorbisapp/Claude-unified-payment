package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import com.yorbisapp.entity.PaymentGateway.ProviderHeader;


@Repository
public interface ProviderHeaderRepository extends JpaRepository<ProviderHeader, Long> {
    List<ProviderHeader> findByProvider(PaymentProvider provider);

    Optional<ProviderHeader> findByProviderAndHeaderName(PaymentProvider provider, String headerName);

    List<ProviderHeader> findByProviderAndIsRequiredTrue(PaymentProvider provider);
}
