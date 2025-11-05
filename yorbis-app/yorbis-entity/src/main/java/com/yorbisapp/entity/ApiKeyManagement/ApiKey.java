package com.yorbisapp.entity.ApiKeyManagement;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_api_keys")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiKey implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long keyId;
    @Column(unique = true, length = 36)
    private String apiKeyGuid;
    @Column(nullable = false, length = 512)
    private String apiKeyHash;
    @Column(nullable = false, length = 50)
    private String apiKeyMasked;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String keyName;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private KeyType keyType = KeyType.LIVE;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String permissionsJson;
    @Builder.Default
    private Integer rateLimitPerMinute = 100;
    @Builder.Default
    private Long rateLimitPerDay = 1000000L;
    private String ipWhitelistJson;
    private String ipBlocklistJson;
    private String webhookUrl;
    private String webhookSecretEncrypted;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    private LocalDateTime lastUsedAt;
    private LocalDateTime expiresAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum KeyType {
        LIVE, TEST, WEBHOOK, ADMIN
    }
}
