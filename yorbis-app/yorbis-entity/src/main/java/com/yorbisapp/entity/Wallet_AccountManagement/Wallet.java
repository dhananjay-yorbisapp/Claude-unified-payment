package com.yorbisapp.entity.Wallet_AccountManagement;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_wallets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wallet implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long walletId;
    @Column(unique = true, length = 36)
    private String walletGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    private String walletName;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private WalletType walletType = WalletType.PRIMARY;
    @Column(nullable = false, length = 3)
    private String currencyCode;
    @Builder.Default
    private BigDecimal balance = BigDecimal.ZERO;
    @Builder.Default
    private BigDecimal availableBalance = BigDecimal.ZERO;
    @Builder.Default
    private BigDecimal holdBalance = BigDecimal.ZERO;
    private String providerWalletId;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private WalletStatus status = WalletStatus.ACTIVE;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum WalletType {
        PRIMARY, SAVINGS, BUSINESS, ESCROW
    }

    public enum WalletStatus {
        ACTIVE, INACTIVE, FROZEN, CLOSED
    }
}
