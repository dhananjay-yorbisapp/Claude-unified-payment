package com.yorbisapp.entity.Logging_Audit;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

import com.yorbisapp.entity.ApiKeyManagement.ApiKey;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.PaymentGateway.ApiOperation;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_api_request_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiRequestLog implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;
    @Column(unique = true, length = 36)
    private String logGuid;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "api_key_id")
    private ApiKey apiKey;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operation_id")
    private ApiOperation operation;
    @Column(nullable = false)
    private String endpoint;
    @Column(nullable = false, length = 10)
    private String httpMethod;
    private String requestHeaders;
    private String requestBodyEncrypted;
    private Integer responseStatusCode;
    private String responseBody;
    private Integer responseTimeMs;
    private String ipAddress;
    private String userAgent;
    private String errorCode;
    private String errorMessage;
    @CreationTimestamp
    private LocalDateTime createdAt;
}