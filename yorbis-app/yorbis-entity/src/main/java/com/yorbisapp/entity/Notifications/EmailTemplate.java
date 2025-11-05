package com.yorbisapp.entity.Notifications;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_email_templates")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailTemplate implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long templateId;
    @Column(unique = true, length = 100)
    private String templateCode;
    @Column(nullable = false)
    private String templateName;
    @Column(nullable = false)
    private String subject;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String bodyHtml;
    private String bodyText;
    private String placeholders;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
