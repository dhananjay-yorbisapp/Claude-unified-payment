package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_api_endpoints")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiEndpoint implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long endpointId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_id")
    private ApiOperation operation;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HttpMethod httpMethod;
    @Column(nullable = false)
    private String endpointPath;
    private String requestTemplate;
    private String responseTemplate;
    @Builder.Default
    private String contentType = "application/json";
    @Builder.Default
    private String acceptType = "application/json";
    @Builder.Default
    private Boolean requiresAuthentication = true;
    @Builder.Default
    private Boolean cacheEnabled = false;
    private Integer cacheTtlSeconds;
    private Integer rateLimitOverride;
    private Integer requestTimeoutSeconds;
    @Builder.Default
    private Boolean retryEnabled = true;
    @Builder.Default
    private Integer maxRetries = 3;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum HttpMethod {
        GET, POST, PUT, DELETE, PATCH
    }
}
