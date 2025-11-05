package com.yorbisapp.entity.SystemConfiguration;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "t_corporate_constants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CorporateConstants implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long constantId;
    @Column(nullable = false, length = 100)
    private String category;
    @Column(nullable = false, length = 100)
    private String code;
    @Column(nullable = false)
    private String displayName;
    private String description;
    @Builder.Default
    private Integer sortOrder = 0;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
