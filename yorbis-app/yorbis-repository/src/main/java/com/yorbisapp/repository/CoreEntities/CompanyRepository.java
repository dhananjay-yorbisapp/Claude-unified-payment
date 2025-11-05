package com.yorbisapp.repository.CoreEntities;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.Company;


@Repository
public interface CompanyRepository extends JpaRepository<Company, Long>, JpaSpecificationExecutor<Company> {
    Optional<Company> findByCompanyGuid(String companyGuid);

    Optional<Company> findByRegistrationNumber(String registrationNumber);

    Optional<Company> findByTaxId(String taxId);

    List<Company> findByStatus(Company.CompanyStatus status);

    List<Company> findByCountryCode(String countryCode);

    Page<Company> findByCompanyNameContainingIgnoreCase(String name, Pageable pageable);

    @Query("SELECT c FROM Company c WHERE c.isVerified = true AND c.status = 'ACTIVE'")
    List<Company> findAllActiveVerifiedCompanies();
}
