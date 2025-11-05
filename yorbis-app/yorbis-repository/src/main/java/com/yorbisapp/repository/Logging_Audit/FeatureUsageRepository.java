package com.yorbisapp.repository.Logging_Audit;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Logging_Audit.FeatureUsage;


@Repository
public interface FeatureUsageRepository extends JpaRepository<FeatureUsage, Long> {
    List<FeatureUsage> findByUser(User  user);

    List<FeatureUsage> findByCompany(Company company);

    Optional<FeatureUsage> findByUserAndFeatureName(User user, String featureName);

    @Query("SELECT fu FROM FeatureUsage fu WHERE fu.user.userId = :userId ORDER BY fu.usageCount DESC")
    List<FeatureUsage> findTopFeaturesByUserId(@Param("userId") Long userId);
}
