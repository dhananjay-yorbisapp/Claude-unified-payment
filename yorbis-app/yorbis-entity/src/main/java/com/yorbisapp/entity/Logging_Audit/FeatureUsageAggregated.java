package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_feature_usage_aggregated")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeatureUsageAggregated implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aggId;
    @Column(nullable = false)
    private String featureName;
    private String featureCategory;
    @Builder.Default
    private Integer totalUsers = 0;
    @Builder.Default
    private Long totalUsageCount = 0L;
    @Column(nullable = false)
    private LocalDate aggregationDate;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
