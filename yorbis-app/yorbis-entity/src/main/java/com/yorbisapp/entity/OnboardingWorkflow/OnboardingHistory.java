package com.yorbisapp.entity.OnboardingWorkflow;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_onboarding_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OnboardingHistory implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long historyId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_id")
    private ParkingStation parkingStation;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OnboardingAction action;
    private String actionDetails;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "performed_by")
    private User performedBy;
    @CreationTimestamp
    private LocalDateTime performedAt;

    public enum OnboardingAction {
        SUBMITTED, UNDER_REVIEW, DOCUMENT_VERIFIED, APPROVED, REJECTED, PROVIDER_ASSIGNED, COMPLETED, CANCELLED
    }
}
