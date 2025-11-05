package com.yorbisapp.entity.OnboardingWorkflow;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_rfi_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RfiRequest implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rfiId;
    @Column(unique = true, length = 36)
    private String rfiGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parking_id")
    private ParkingStation parkingStation;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String rfiType;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String rfiDescription;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "requested_by")
    private User requestedBy;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private RfiStatus status = RfiStatus.PENDING;
    private String responseText;
    private LocalDateTime respondedAt;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum RfiStatus {
        PENDING, SUBMITTED, APPROVED, REJECTED
    }
}
