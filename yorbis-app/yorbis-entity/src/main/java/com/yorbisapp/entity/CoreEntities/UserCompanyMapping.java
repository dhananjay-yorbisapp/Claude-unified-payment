package com.yorbisapp.entity.CoreEntities;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_user_company_mapping")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCompanyMapping implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mappingId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole userRole;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private MappingStatus status = MappingStatus.ACTIVE;
    @CreationTimestamp
    private LocalDateTime joinedAt;

    public enum UserRole {
        ADMIN, MANAGER, OPERATOR, VIEWER
    }

    public enum MappingStatus {
        ACTIVE, INACTIVE
    }
}