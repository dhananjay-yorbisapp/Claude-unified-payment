package com.yorbisapp.entity.PaymentGateway;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_field_mappings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldMapping implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mappingId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "provider_id")
    private PaymentProvider provider;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_id")
    private ApiOperation operation;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MappingDirection mappingDirection;
    @Column(nullable = false)
    private String yorbisFieldName;
    @Column(nullable = false)
    private String providerFieldName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FieldDataType fieldDataType;
    private String transformationType;
    private String transformationConfig;
    @Builder.Default
    private Boolean isRequired = false;
    private String defaultValue;
    private String validationRegex;
    private String nestedFieldPath;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    public enum MappingDirection {
        REQUEST, RESPONSE
    }

    public enum FieldDataType {
        STRING, NUMBER, DECIMAL, DATE, DATETIME, BOOLEAN, ARRAY, OBJECT, FILE
    }
}
