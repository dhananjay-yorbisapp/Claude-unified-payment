package com.yorbisapp.entity.Transaction_Payments;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "t_fx_rates")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class FxRate implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long rateId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "provider_id") private PaymentProvider provider;
    @Column(nullable = false, length = 3) private String fromCurrency;
    @Column(nullable = false, length = 3) private String toCurrency;
    @Column(nullable = false, precision = 18, scale = 8) private BigDecimal exchangeRate;
    @Column(precision = 18, scale = 8) private BigDecimal buyRate;
    @Column(precision = 18, scale = 8) private BigDecimal sellRate;
    @Column(precision = 18, scale = 8) private BigDecimal midRate;
    @CreationTimestamp private LocalDateTime rateTimestamp;
}
