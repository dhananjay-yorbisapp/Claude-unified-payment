package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.yorbisapp.entity.CoreEntities.User;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_payment_providers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentProvider implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long providerId;
    @Column(unique = true, length = 50)
    private String providerCode;
    @Column(nullable = false)
    private String providerName;
    private String providerDescription;
    @Column(nullable = false)
    private String apiBaseUrl;
    private String webhookBaseUrl;
    private String apiVersion;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthType authType;
    private String authHeaderName;
    @Builder.Default
    private Boolean isActive = true;
    @Builder.Default
    private Boolean isProduction = false;
    private String supportedCurrencies;
    private String supportedCountries;
    @Builder.Default
    private Integer rateLimitPerMinute = 1000;
    @Builder.Default
    private Integer requestTimeoutSeconds = 30;
    @Builder.Default
    private Integer retryAttempts = 3;
    @Builder.Default
    private Integer retryDelayMs = 1000;
    @Builder.Default
    private Boolean webhookEnabled = false;
    private String webhookSecretEncrypted;
    private String customProperties;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedBy;

    public enum AuthType {
        API_KEY, BEARER_TOKEN, OAUTH2, BASIC_AUTH, CUSTOM
    }
}
