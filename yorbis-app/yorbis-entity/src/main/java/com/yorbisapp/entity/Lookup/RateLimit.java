package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_rate_limits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RateLimit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long limitId;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntityType entityType;
    @Column(nullable = false)
    private String entityId;
    private String endpoint;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LimitType limitType;
    @Column(nullable = false)
    private Integer limitValue;
    @Builder.Default
    private Integer currentCount = 0;
    @Column(nullable = false)
    private LocalDateTime resetAt;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum EntityType {
        USER, COMPANY, API_KEY, IP_ADDRESS
    }

    public enum LimitType {
        PER_MINUTE, PER_HOUR, PER_DAY
    }
}
