package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_provider_headers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderHeader implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long headerId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @Column(nullable = false)
    private String headerName;
    private String headerValueEncrypted;
    @Builder.Default
    private Boolean isEncrypted = false;
    @Builder.Default
    private Boolean isRequired = false;
    private String appliesToOperations;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
