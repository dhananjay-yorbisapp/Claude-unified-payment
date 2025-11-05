package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Lookup.ComplianceCheck;


@Repository
public interface ComplianceCheckRepository extends JpaRepository<ComplianceCheck, Long> {
    Optional<ComplianceCheck> findByCheckGuid(String checkGuid);

    List<ComplianceCheck> findByCustomer(User customer);

    List<ComplianceCheck> findByCompany(Company company);

    List<ComplianceCheck> findByCheckStatus(ComplianceCheck.CheckStatus status);
}
