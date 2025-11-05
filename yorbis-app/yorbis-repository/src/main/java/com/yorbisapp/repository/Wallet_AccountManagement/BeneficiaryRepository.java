package com.yorbisapp.repository.Wallet_AccountManagement;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Wallet_AccountManagement.Beneficiary;


@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    Optional<Beneficiary> findByBeneficiaryGuid(String beneficiaryGuid);

    List<Beneficiary> findByCustomer(User customer);

    List<Beneficiary> findByCompany(Company company);

    List<Beneficiary> findByCustomerAndStatus(User customer, Beneficiary.BeneficiaryStatus status);

    Page<Beneficiary> findByCustomerAndBeneficiaryNameContainingIgnoreCase(User customer, String name,
            Pageable pageable);

    @Query("SELECT b FROM Beneficiary b WHERE b.company.companyId = :companyId AND b.status = 'ACTIVE'")
    List<Beneficiary> findActiveByCompanyId(@Param("companyId") Long companyId);
}