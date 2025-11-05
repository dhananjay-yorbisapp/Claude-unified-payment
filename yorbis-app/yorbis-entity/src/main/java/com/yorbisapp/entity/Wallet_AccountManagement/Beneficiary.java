package com.yorbisapp.entity.Wallet_AccountManagement;

import java.io.Serializable;
import java.time.LocalDateTime; 
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "t_beneficiaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long beneficiaryId;
    @Column(unique = true, length = 36)
    private String beneficiaryGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String beneficiaryName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BeneficiaryType beneficiaryType;
    private String email;
    private String phoneNumber;
    @Column(nullable = false, length = 2)
    private String countryCode;
    private String accountNumberEncrypted;
    @Enumerated(EnumType.STRING)
    private BenAccountType accountType;
    private String bankName;
    private String bankCode;
    private String iban;
    private String swiftCode;
    private String sortCode;
    private String routingNumber;
    private String currencyCode;
    private String purposeOfPayment;
    private String providerBeneficiaryId;
    @Builder.Default
    private Boolean isVerified = false;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private BeneficiaryStatus status = BeneficiaryStatus.ACTIVE;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum BeneficiaryType {
        INDIVIDUAL, BUSINESS
    }

    public enum BenAccountType {
        SAVINGS, CHECKING, BUSINESS, CURRENT
    }

    public enum BeneficiaryStatus {
        ACTIVE, INACTIVE, BLOCKED
    }
}
