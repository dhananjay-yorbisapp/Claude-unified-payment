package com.yorbisapp.entity.CoreEntities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_stakeholders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stakeholder implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stakeholderId;
    @Column(unique = true, length = 36)
    private String stakeholderGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StakeholderType stakeholderType;
    private String firstName;
    private String lastName;
    private String corporateName;
    private String registrationNumber;
    private String email;
    private String phoneNumber;
    private String countryCode;
    private BigDecimal ownershipPercentage;
    @Builder.Default
    private Boolean isBeneficialOwner = false;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StakeholderStatus status = StakeholderStatus.ACTIVE;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum StakeholderType {
        INDIVIDUAL, CORPORATE
    }

    public enum StakeholderStatus {
        ACTIVE, INACTIVE
    }
}
