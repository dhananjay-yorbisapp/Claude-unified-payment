package com.yorbisapp.entity.Lookup;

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
@Table(name = "t_transaction_limits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionLimit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long limitId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private User customer;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LimitTimePeriod limitType;
    @Column(nullable = false, length = 3)
    private String currencyCode;
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal limitAmount;
    @Builder.Default
    private BigDecimal currentUsage = BigDecimal.ZERO;
    private LocalDateTime resetAt;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum LimitTimePeriod {
        PER_TRANSACTION, DAILY, WEEKLY, MONTHLY, YEARLY
    }
}
