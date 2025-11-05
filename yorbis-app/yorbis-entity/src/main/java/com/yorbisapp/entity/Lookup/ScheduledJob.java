package com.yorbisapp.entity.Lookup;

import java.io.Serializable;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "t_scheduled_jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduledJob implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;
    @Column(unique = true, nullable = false)
    private String jobName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType;
    @Column(nullable = false, length = 100)
    private String scheduleCron;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private JobStatus jobStatus = JobStatus.ACTIVE;
    private LocalDateTime lastRunAt;
    private LocalDateTime nextRunAt;
    @Enumerated(EnumType.STRING)
    private RunStatus lastRunStatus;
    private String lastErrorMessage;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum JobType {
        SYNC, CLEANUP, REPORT, NOTIFICATION, CACHE_REFRESH
    }

    public enum JobStatus {
        ACTIVE, INACTIVE, RUNNING, FAILED
    }

    public enum RunStatus {
        SUCCESS, FAILED, PARTIAL
    }
}
