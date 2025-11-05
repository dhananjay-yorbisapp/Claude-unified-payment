package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.ApiEndpoint;
import com.yorbisapp.entity.PaymentGateway.ApiOperation;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;

@Repository
public interface ApiEndpointRepository extends JpaRepository<ApiEndpoint, Long> {
    Optional<ApiEndpoint> findByProviderAndOperation(PaymentProvider provider, ApiOperation operation);

    List<ApiEndpoint> findByProvider(PaymentProvider provider);

    List<ApiEndpoint> findByOperation(ApiOperation operation);

    @Query("SELECT ae FROM ApiEndpoint ae WHERE ae.provider.providerId = :providerId AND ae.isActive = true")
    List<ApiEndpoint> findActiveEndpointsByProvider(@Param("providerId") Long providerId);
}
