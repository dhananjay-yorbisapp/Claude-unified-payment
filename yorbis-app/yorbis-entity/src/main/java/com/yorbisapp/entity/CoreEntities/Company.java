package com.yorbisapp.entity.CoreEntities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.yorbisapp.entity.Wallet_AccountManagement.BankAccount;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;
    @Column(unique = true, length = 36)
    private String companyGuid;
    @Column(nullable = false)
    private String companyName;
    private String registeredAddress;
    private String city;
    private String state;
    private String countryCode;
    private String postalCode;
    private String incorporationCountry;
    @Column(unique = true)
    private String registrationNumber;
    @Column(unique = true)
    private String taxId;
    private String businessType;
    private String industry;
    private BigDecimal annualTurnover;
    private BigDecimal expectedMonthlyVolume;
    private String intendedUseOfAccount;
    private Integer numberOfEmployees;
    private String websiteUrl;
    private String contactEmail;
    private String contactPhone;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "primary_contact_user_id")
    private User primaryContactUser;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "default_bank_account_id")
    private BankAccount defaultBankAccount;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private CompanyStatus status = CompanyStatus.DRAFT;
    @Builder.Default
    private Boolean isVerified = false;
    private LocalDateTime verifiedOn;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private User verifiedBy;
    private String lastMessage;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdByUser;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedByUser;

    public enum CompanyStatus {
        DRAFT, SUBMITTED, VERIFIED, ACTIVE, SUSPENDED, REJECTED
    }
}