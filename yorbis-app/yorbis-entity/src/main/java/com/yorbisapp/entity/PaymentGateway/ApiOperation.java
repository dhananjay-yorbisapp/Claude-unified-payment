package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_api_operations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiOperation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long operationId;
    @Column(unique = true, length = 100)
    private String operationCode;
    @Column(nullable = false)
    private String operationName;
    private String operationDescription;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OperationCategory operationCategory;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum OperationCategory {
        ONBOARDING, PAYMENT, TRANSFER, REFUND, INQUIRY, COMPLIANCE
    }
}
