package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_currency_pairs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CurrencyPair implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pairId;
    @Column(nullable = false, length = 3)
    private String fromCurrency;
    @Column(nullable = false, length = 3)
    private String toCurrency;
    @Builder.Default
    private Boolean isActive = true;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private BigDecimal feePercentage;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
