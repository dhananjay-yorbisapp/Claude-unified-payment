package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_feature_usage")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeatureUsage implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usageId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String featureName;
    private String featureCategory;
    @Builder.Default
    private Integer usageCount = 1;
    private LocalDateTime lastUsedAt;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
