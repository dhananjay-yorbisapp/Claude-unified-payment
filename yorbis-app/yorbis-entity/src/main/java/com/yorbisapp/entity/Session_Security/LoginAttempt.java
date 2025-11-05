package com.yorbisapp.entity.Session_Security;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_login_attempts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginAttempt implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attemptId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false, length = 50)
    private String ipAddress;
    private String userAgent;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AttemptResult attemptResult;
    private String failureReason;
    @CreationTimestamp
    private LocalDateTime attemptedAt;

    public enum AttemptResult {
        SUCCESS, FAILED, BLOCKED
    }
}