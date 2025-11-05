package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_provider_error_codes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderErrorCode implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long errorCodeId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Column(nullable = false, length = 100)
    private String providerErrorCode;
    private String providerErrorMessage;
    @Column(nullable = false, length = 100)
    private String yorbisErrorCode;
    @Column(nullable = false)
    private String yorbisErrorMessage;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ErrorCategory errorCategory;
    @Builder.Default
    private Boolean isRetryable = false;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum ErrorCategory {
        VALIDATION, AUTHENTICATION, AUTHORIZATION, BUSINESS, SYSTEM
    }
}