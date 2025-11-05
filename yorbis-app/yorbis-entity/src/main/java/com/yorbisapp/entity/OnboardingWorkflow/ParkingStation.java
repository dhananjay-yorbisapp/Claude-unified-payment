package com.yorbisapp.entity.OnboardingWorkflow;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_parking_station")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingStation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingId;
    @Column(unique = true, length = 36)
    private String parkingGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    private String requestedProviders;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String onboardingDataEncrypted;
    @Builder.Default
    private Integer documentsSubmittedCount = 0;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private SubmissionStatus submissionStatus = SubmissionStatus.SUBMITTED;
    private String reviewNotes;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_provider_id")
    private PaymentProvider assignedProvider;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private User approvedBy;
    private String approvalNotes;
    private String rejectionReason;
    @CreationTimestamp
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime expiresAt;

    public enum SubmissionStatus {
        SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, APPROVED_TO_PROVIDER, COMPLETED
    }
}
