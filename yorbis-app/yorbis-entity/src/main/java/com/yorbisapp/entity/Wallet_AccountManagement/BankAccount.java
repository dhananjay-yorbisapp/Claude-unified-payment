package com.yorbisapp.entity.Wallet_AccountManagement;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_bank_accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccount implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;
    @Column(unique = true, length = 36)
    private String accountGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Column(nullable = false)
    private String accountHolderName;
    @Column(nullable = false)
    private String bankName;
    private String bankCode;
    @Column(nullable = false)
    private String accountNumberEncrypted;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;
    private String currencyCode;
    private String iban;
    private String swiftCode;
    private String countryCode;
    @Builder.Default
    private Boolean isVerified = false;
    @Builder.Default
    private Boolean isPrimary = false;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private AccountStatus status = AccountStatus.PENDING_VERIFICATION;
    private String lastMessage;
    private String providerInstrumentId;
    @CreationTimestamp
    private LocalDateTime linkedAt;
    private LocalDateTime verifiedAt;

    public enum AccountType {
        SAVINGS, CHECKING, BUSINESS, CURRENT
    }

    public enum AccountStatus {
        ACTIVE, INACTIVE, PENDING_VERIFICATION, REJECTED
    }
}