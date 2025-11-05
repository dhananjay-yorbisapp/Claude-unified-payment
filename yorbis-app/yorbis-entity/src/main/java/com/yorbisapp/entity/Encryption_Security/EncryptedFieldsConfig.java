package com.yorbisapp.entity.Encryption_Security;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_encrypted_fields_config")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EncryptedFieldsConfig implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long configId;
    @Column(nullable = false, length = 100)
    private String tableName;
    @Column(nullable = false, length = 100)
    private String columnName;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "encryption_key_id")
    private EncryptionKey encryptionKey;
    @Column(nullable = false, length = 50)
    private String encryptionAlgorithm;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
