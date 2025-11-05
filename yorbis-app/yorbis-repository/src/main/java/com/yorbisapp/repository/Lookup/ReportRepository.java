package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Lookup.Report;


@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    Optional<Report> findByReportGuid(String reportGuid);

    List<Report> findByGeneratedBy(User user);

    List<Report> findByReportType(Report.ReportType reportType);

    List<Report> findByStatus(Report.ReportStatus status);
}
