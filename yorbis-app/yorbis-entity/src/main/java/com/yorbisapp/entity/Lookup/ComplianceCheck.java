package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_compliance_checks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceCheck implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long checkId;
    @Column(unique = true, length = 36)
    private String checkGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CheckType checkType;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CheckStatus checkStatus;
    private String provider;
    private String requestData;
    private String responseData;
    private BigDecimal riskScore;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checked_by")
    private User checkedBy;
    @CreationTimestamp
    private LocalDateTime checkedAt;

    public enum CheckType {
        KYC, AML, SANCTIONS, PEP, ADVERSE_MEDIA
    }

    public enum CheckStatus {
        PENDING, IN_PROGRESS, PASSED, FAILED, MANUAL_REVIEW
    }
}
