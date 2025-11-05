package com.yorbisapp.entity.SystemConfiguration;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.UpdateTimestamp;
import com.yorbisapp.entity.CoreEntities.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_system_settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemSettings implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long settingId;
    @Column(unique = true, nullable = false)
    private String settingKey;
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String settingValue;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SettingType settingType;
    private String description;
    @Builder.Default
    private Boolean isEncrypted = false;
    @Builder.Default
    private Boolean isActive = true;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedBy;

    public enum SettingType {
        STRING, NUMBER, BOOLEAN, JSON
    }
}
