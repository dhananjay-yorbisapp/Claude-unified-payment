package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;
    @Column(unique = true, length = 36)
    private String reportGuid;
    @Column(nullable = false)
    private String reportName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportType reportType;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "generated_by")
    private User generatedBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    private String filtersJson;
    private String filePath;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ReportStatus status = ReportStatus.GENERATING;
    @CreationTimestamp
    private LocalDateTime generatedAt;
    private LocalDateTime expiresAt;

    public enum ReportType {
        TRANSACTION, CASHFLOW, COMPLIANCE, USAGE, CUSTOM
    }

    public enum ReportStatus {
        GENERATING, COMPLETED, FAILED
    }
}
