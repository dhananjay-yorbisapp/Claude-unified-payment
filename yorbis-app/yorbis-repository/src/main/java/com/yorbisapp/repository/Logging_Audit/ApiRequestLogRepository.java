package com.yorbisapp.repository.Logging_Audit;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Logging_Audit.ApiRequestLog;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;

@Repository
public interface ApiRequestLogRepository extends JpaRepository<ApiRequestLog, Long> {
    Optional<ApiRequestLog> findByLogGuid(String logGuid);

    List<ApiRequestLog> findByUser(User user);

    List<ApiRequestLog> findByProvider(PaymentProvider provider);

    Page<ApiRequestLog> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

    @Query("SELECT COUNT(arl) FROM ApiRequestLog arl WHERE arl.user.userId = :userId AND arl.createdAt >= :since")
    long countRequestsByUserSince(@Param("userId") Long userId, @Param("since") LocalDateTime since);
}
