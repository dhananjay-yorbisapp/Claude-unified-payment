package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Transaction_Payments.Transaction;
import com.yorbisapp.entity.Wallet_AccountManagement.Wallet;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_wallet_audit")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WalletAudit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
    @Column(nullable = false)
    private String action;
    private BigDecimal oldBalance;
    private BigDecimal newBalance;
    private BigDecimal amountChanged;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id")
    private Transaction transaction;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by")
    private User changedBy;
    @CreationTimestamp
    private LocalDateTime changedAt;
}
