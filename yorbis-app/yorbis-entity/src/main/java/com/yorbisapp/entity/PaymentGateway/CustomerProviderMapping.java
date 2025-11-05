package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_customer_provider_mappings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerProviderMapping implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mappingId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Column(nullable = false)
    private String providerCustomerId;
    private String providerCustomerReference;
    private String providerAccountNumber;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private OnboardingStatus onboardingStatus = OnboardingStatus.PENDING;
    private LocalDateTime onboardingDate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private User approvedBy;
    private LocalDateTime approvalDate;
    private String rejectionReason;
    private String customProperties;
    @Builder.Default
    private Boolean isPrimaryProvider = true;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum OnboardingStatus {
        PENDING, UNDER_REVIEW, APPROVED, REJECTED, ACTIVE, SUSPENDED
    }
}
