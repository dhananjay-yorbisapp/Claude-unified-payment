package com.yorbisapp.entity.CoreEntities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List; 

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.yorbisapp.entity.Session_Security.UserSession;

@Entity
@Table(name = "t_users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(unique = true, length = 36)
    private String userGuid;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String passwordHash;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String address1;
    private String address2;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String nationality;
    private String last4; // last 4 of SSN or equivalent
    private BigDecimal ownershipShare; // percentage of ownership in company
    private String position;
    private Boolean controlProng; // true/false
    private String jobTitle;
    @Builder.Default
    private Boolean isStakeholder = false;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType userType;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private UserStatus status = UserStatus.ACTIVE;
    private LocalDate dateOfBirth;
    private String countryCode;
    @Builder.Default
    private String timezone = "UTC";
    @Builder.Default
    private Boolean isEmailVerified = false;
    private String emailVerificationToken;
    private String passwordResetToken;
    private LocalDateTime passwordResetExpiresAt;
    @Builder.Default
    private Boolean mfaEnabled = false;
    private String mfaSecretEncrypted;
    private LocalDateTime lastLoginAt;
    @Builder.Default
    private Integer loginAttempts = 0;
    private LocalDateTime lockedUntil;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private String createdBy;
    private String updatedBy;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserCompanyMapping> companyMappings;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserSession> sessions;

    public enum UserType {
        ADMIN, CORPORATE, INDIVIDUAL
    }

    public enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED, DELETED
    }
} 
