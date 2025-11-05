package com.yorbisapp.repository.Logging_Audit;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Logging_Audit.FeatureUsageAggregated;


@Repository
public interface FeatureUsageAggregatedRepository extends JpaRepository<FeatureUsageAggregated, Long> {
    Optional<FeatureUsageAggregated> findByFeatureNameAndAggregationDate(String featureName, LocalDate date);

    List<FeatureUsageAggregated> findByAggregationDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT fua FROM FeatureUsageAggregated fua ORDER BY fua.totalUsageCount DESC")
    List<FeatureUsageAggregated> findTopFeatures(Pageable pageable);
}
