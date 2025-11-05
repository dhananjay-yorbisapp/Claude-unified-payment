package com.yorbisapp.entity.Encryption_Security;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_encryption_keys")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EncryptionKey implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long keyId;
    @Column(unique = true, length = 36)
    private String keyGuid;
    @Column(nullable = false)
    private String keyName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KeyPurpose keyPurpose;
    @Column(nullable = false, length = 50)
    private String algorithm;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String keyValueEncrypted;
    @Builder.Default
    private Boolean isActive = true;
    private LocalDateTime rotationDate;
    private LocalDateTime expiresAt;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum KeyPurpose {
        DATA, TOKEN, SESSION, DOCUMENT
    }
}