package com.yorbisapp.repository.CoreEntities;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.Stakeholder;


@Repository
public interface StakeholderRepository extends JpaRepository<Stakeholder, Long> {
    Optional<Stakeholder> findByStakeholderGuid(String stakeholderGuid);

    List<Stakeholder> findByCompany(Company company);

    List<Stakeholder> findByCompanyAndStakeholderType(Company company, Stakeholder.StakeholderType type);

    List<Stakeholder> findByIsBeneficialOwnerTrue();

    @Query("SELECT s FROM Stakeholder s WHERE s.company.companyId = :companyId AND s.ownershipPercentage >= :minPercentage")
    List<Stakeholder> findMajorStakeholders(@Param("companyId") Long companyId,
            @Param("minPercentage") Double minPercentage);

    Optional<Stakeholder> findByRegistrationNumber(String registrationNumber);
}
