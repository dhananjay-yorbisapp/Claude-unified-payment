package com.yorbisapp.repository.Lookup;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Lookup.RateLimit;


@Repository
public interface RateLimitRepository extends JpaRepository<RateLimit, Long> {
    Optional<RateLimit> findByEntityTypeAndEntityIdAndEndpointAndLimitType(
            RateLimit.EntityType entityType, String entityId, String endpoint, RateLimit.LimitType limitType);

    @Query("SELECT rl FROM RateLimit rl WHERE rl.resetAt <= :now")
    List<RateLimit> findExpiredLimits(@Param("now") LocalDateTime now);
}
