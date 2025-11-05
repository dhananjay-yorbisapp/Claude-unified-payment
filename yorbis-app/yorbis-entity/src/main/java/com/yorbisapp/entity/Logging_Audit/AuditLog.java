package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "t_audit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;
    @Column(unique = true, length = 36)
    private String auditGuid;
    @Column(nullable = false, length = 100)
    private String tableName;
    @Column(nullable = false)
    private Long recordId;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuditAction action;
    private String oldValues;
    private String newValues;
    private String changedFields;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "performed_by")
    private User performedBy;
    private String ipAddress;
    private String userAgent;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum AuditAction {
        INSERT, UPDATE, DELETE, SELECT
    }
}
