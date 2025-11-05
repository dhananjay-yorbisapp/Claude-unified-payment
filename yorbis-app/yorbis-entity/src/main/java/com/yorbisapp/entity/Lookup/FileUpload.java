package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_file_uploads")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileUpload implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fileId;
    @Column(unique = true, length = 36)
    private String fileGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String fileName;
    @Column(nullable = false)
    private String filePath;
    @Column(nullable = false)
    private Long fileSize;
    @Column(nullable = false, length = 100)
    private String fileType;
    private String mimeType;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UploadPurpose uploadPurpose;
    private String relatedEntityType;
    private Long relatedEntityId;
    @Builder.Default
    private Boolean isEncrypted = false;
    @CreationTimestamp
    private LocalDateTime uploadedAt;

    public enum UploadPurpose {
        ONBOARDING, RFI, COMPLIANCE, DOCUMENT, OTHER
    }
}
