package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_webhook_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebhookEvent implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;
    @Column(unique = true, length = 36)
    private String eventGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Column(nullable = false, length = 100)
    private String eventType;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String payload;
    private String signature;
    @Builder.Default
    private Boolean isVerified = false;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ProcessingStatus processingStatus = ProcessingStatus.PENDING;
    private LocalDateTime processedAt;
    @Builder.Default
    private Integer retryCount = 0;
    private String errorMessage;
    @CreationTimestamp
    private LocalDateTime receivedAt;

    public enum ProcessingStatus {
        PENDING, PROCESSING, COMPLETED, FAILED
    }
}
