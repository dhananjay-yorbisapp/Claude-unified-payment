package com.yorbisapp.entity.Notifications;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;
    @Column(unique = true, length = 36)
    private String notificationGuid;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType notificationType;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;
    private String relatedEntityType;
    private Long relatedEntityId;
    @Builder.Default
    private Boolean isRead = false;
    private LocalDateTime readAt;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Priority priority = Priority.MEDIUM;
    private LocalDateTime expiresAt;
    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum NotificationType {
        INFO, SUCCESS, WARNING, ERROR, TRANSACTION, SYSTEM
    }

    public enum Priority {
        LOW, MEDIUM, HIGH, URGENT
    }
}
