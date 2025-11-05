package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.yorbisapp.entity.CoreEntities.User;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_provider_credentials")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderCredential implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long credentialId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CredentialType credentialType;
    @Column(nullable = false)
    private String credentialName;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String credentialValueEncrypted;
    @Builder.Default
    private String encryptionAlgorithm = "AES-256-GCM";
    @Builder.Default
    private Boolean isEncrypted = true;
    @Builder.Default
    private Boolean isActive = true;
    private String maskedValue;
    private LocalDateTime expiryDate;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum CredentialType {
        API_KEY, SECRET_KEY, OAUTH_TOKEN, USERNAME, PASSWORD, CERTIFICATE
    }
}
