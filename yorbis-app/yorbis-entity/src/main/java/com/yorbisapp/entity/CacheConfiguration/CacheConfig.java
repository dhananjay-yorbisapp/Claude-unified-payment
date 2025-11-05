package com.yorbisapp.entity.CacheConfiguration;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_cache_config")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CacheConfig implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cacheId;
    @Column(unique = true, nullable = false)
    private String cacheKeyPattern;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CacheType cacheType;
    @Column(nullable = false)
    private Integer ttlSeconds;
    private String invalidationTrigger;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum CacheType {
        PROVIDER_CONFIG, CUSTOMER_MAPPING, SESSION, API_RESPONSE
    }
}
