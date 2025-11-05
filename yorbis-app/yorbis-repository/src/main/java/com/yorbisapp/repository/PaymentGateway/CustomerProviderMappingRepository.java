package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.PaymentGateway.CustomerProviderMapping;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;


@Repository
public interface CustomerProviderMappingRepository extends JpaRepository<CustomerProviderMapping, Long> {
    Optional<CustomerProviderMapping> findByCustomerAndProvider(User customer, PaymentProvider provider);

    Optional<CustomerProviderMapping> findByCustomerAndIsActiveTrue(User customer);

    Optional<CustomerProviderMapping> findByProviderCustomerId(String providerCustomerId);

    List<CustomerProviderMapping> findByProvider(PaymentProvider provider);

    List<CustomerProviderMapping> findByOnboardingStatus(CustomerProviderMapping.OnboardingStatus status);

    @Query("SELECT cpm FROM CustomerProviderMapping cpm WHERE cpm.customer.userGuid = :customerGuid AND cpm.isActive = true")
    Optional<CustomerProviderMapping> findActiveByCustomerGuid(@Param("customerGuid") String customerGuid);

    @Query("SELECT COUNT(cpm) FROM CustomerProviderMapping cpm WHERE cpm.provider.providerCode = :providerCode AND cpm.isActive = true")
    long countActiveCustomersByProvider(@Param("providerCode") String providerCode);
}
