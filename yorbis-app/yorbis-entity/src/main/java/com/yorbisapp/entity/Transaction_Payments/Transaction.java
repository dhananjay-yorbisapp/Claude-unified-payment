package com.yorbisapp.entity.Transaction_Payments;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.PaymentGateway.ApiOperation;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import com.yorbisapp.entity.Wallet_AccountManagement.Beneficiary;
import com.yorbisapp.entity.Wallet_AccountManagement.Wallet;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    @Column(unique = true, length = 36)
    private String transactionGuid;
    @Column(unique = true, length = 100)
    private String transactionReference;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "beneficiary_id")
    private Beneficiary beneficiary;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType transactionType;
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal amount;
    @Column(nullable = false, length = 3)
    private String currencyCode;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private TransactionStatus status = TransactionStatus.INITIATED;
    private String description;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operation_id")
    private ApiOperation operation;
    private String providerTransactionId;
    private String providerTrackingNumber;
    private String providerReferenceCode;
    private String requestPayloadEncrypted;
    private String responsePayload;
    private String errorCode;
    private String errorMessage;
    private LocalDateTime estimatedCompletionDate;
    @CreationTimestamp
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum TransactionType {
        PAYMENT, TRANSFER, REFUND, DEPOSIT, WITHDRAWAL, FX_CONVERSION, REVERSAL
    }

    public enum TransactionStatus {
        INITIATED, PENDING, PROCESSING, SUCCESS, FAILED, CANCELLED, REJECTED
    }
}
