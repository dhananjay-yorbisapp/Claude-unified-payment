package com.yorbisapp.repository.Lookup;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Lookup.ScheduledJob;


@Repository
public interface ScheduledJobRepository extends JpaRepository<ScheduledJob, Long> {
    Optional<ScheduledJob> findByJobName(String jobName);

    List<ScheduledJob> findByJobStatus(ScheduledJob.JobStatus status);

    @Query("SELECT sj FROM ScheduledJob sj WHERE sj.nextRunAt <= :now AND sj.jobStatus = 'ACTIVE'")
    List<ScheduledJob> findJobsDueForExecution(@Param("now") LocalDateTime now);
}