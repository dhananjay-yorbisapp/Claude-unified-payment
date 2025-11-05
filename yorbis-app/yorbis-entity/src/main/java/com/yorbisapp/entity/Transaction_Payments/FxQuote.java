package com.yorbisapp.entity.Transaction_Payments;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_fx_quotes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FxQuote implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long quoteId;
    @Column(unique = true, length = 36)
    private String quoteGuid;
    @Column(unique = true, length = 100)
    private String quoteReference;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Column(nullable = false, length = 3)
    private String fromCurrency;
    @Column(nullable = false, length = 3)
    private String toCurrency;
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal fromAmount;
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal toAmount;
    @Column(nullable = false, precision = 18, scale = 8)
    private BigDecimal exchangeRate;
    @Column(precision = 18, scale = 2)
    private BigDecimal feeAmount;
    private String feeCurrency;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private QuoteStatus quoteStatus = QuoteStatus.ACTIVE;
    @Builder.Default
    private Boolean isLocked = false;
    private LocalDateTime expiresAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "associated_transaction_id")
    private Transaction associatedTransaction;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum QuoteStatus {
        ACTIVE, EXPIRED, COMPLETED, CANCELLED
    }
}
