package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_admin_actions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminAction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long actionId;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "admin_user_id")
    private User adminUser;
    @Column(nullable = false, length = 100)
    private String actionType;
    @Column(nullable = false, length = 50)
    private String targetEntityType;
    @Column(nullable = false)
    private Long targetEntityId;
    private String actionDetails;
    private String ipAddress;
    private String userAgent;
    @CreationTimestamp
    private LocalDateTime performedAt;
}
