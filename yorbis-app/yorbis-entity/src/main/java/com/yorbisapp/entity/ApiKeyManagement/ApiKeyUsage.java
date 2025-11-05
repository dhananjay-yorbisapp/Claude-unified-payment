package com.yorbisapp.entity.ApiKeyManagement;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_api_key_usage")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiKeyUsage implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usageId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "api_key_id")
    private ApiKey apiKey;
    @Column(nullable = false)
    private String endpoint;
    @Column(nullable = false, length = 10)
    private String httpMethod;
    @Builder.Default
    private Integer requestCount = 1;
    @Builder.Default
    private Integer successCount = 0;
    @Builder.Default
    private Integer failureCount = 0;
    private Integer avgResponseTimeMs;
    @Column(nullable = false)
    private LocalDate usageDate;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
