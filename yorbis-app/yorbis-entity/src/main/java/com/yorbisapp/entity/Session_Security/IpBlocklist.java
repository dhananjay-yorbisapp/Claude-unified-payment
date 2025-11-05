package com.yorbisapp.entity.Session_Security;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_ip_blocklist")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IpBlocklist implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long blocklistId;
    @Column(nullable = false, length = 50)
    private String ipAddress;
    private String ipRange;
    private String reason;
    private LocalDateTime blockedUntil;
    @Builder.Default
    private Boolean isActive = true;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;
}
