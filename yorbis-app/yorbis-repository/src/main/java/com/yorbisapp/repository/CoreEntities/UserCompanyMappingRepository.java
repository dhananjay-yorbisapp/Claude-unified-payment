package com.yorbisapp.repository.CoreEntities;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.CoreEntities.UserCompanyMapping;


@Repository
public interface UserCompanyMappingRepository extends JpaRepository<UserCompanyMapping, Long> {
    List<UserCompanyMapping> findByUser(User user);

    List<UserCompanyMapping> findByCompany(Company company);

    Optional<UserCompanyMapping> findByUserAndCompany(User user, Company company);

    List<UserCompanyMapping> findByUserRoleAndStatus(UserCompanyMapping.UserRole role,
            UserCompanyMapping.MappingStatus status);

    @Query("SELECT ucm FROM UserCompanyMapping ucm WHERE ucm.user.userId = :userId AND ucm.status = 'ACTIVE'")
    List<UserCompanyMapping> findActiveCompaniesByUserId(@Param("userId") Long userId);

    @Query("SELECT ucm.company.companyId FROM UserCompanyMapping ucm WHERE ucm.user.userGuid = :userGuid AND ucm.status = 'ACTIVE'")
    Optional<Long> findCompanyIdByUserGuid(@Param("userGuid") String userGuid);
}
