package com.yorbisapp.entity.Session_Security;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_user_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSession implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;
    @Column(unique = true, length = 36)
    private String sessionGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @Column(nullable = false, length = 512)
    private String sessionTokenHash;
    private String refreshTokenHash;
    private String ipAddress;
    private String userAgent;
    private String deviceInfo;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private LocalDateTime expiresAt;
    @UpdateTimestamp
    private LocalDateTime lastActivityAt;
}