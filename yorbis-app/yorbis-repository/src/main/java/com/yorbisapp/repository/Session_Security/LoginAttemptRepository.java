package com.yorbisapp.repository.Session_Security;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Session_Security.LoginAttempt;


@Repository
public interface LoginAttemptRepository extends JpaRepository<LoginAttempt, Long> {
    List<LoginAttempt> findByUser(User user);

    List<LoginAttempt> findByEmail(String email);

    @Query("SELECT la FROM LoginAttempt la WHERE la.email = :email AND la.attemptedAt >= :since")
    List<LoginAttempt> findRecentAttemptsByEmail(@Param("email") String email, @Param("since") LocalDateTime since);

    @Query("SELECT COUNT(la) FROM LoginAttempt la WHERE la.ipAddress = :ip AND la.attemptResult = 'FAILED' AND la.attemptedAt >= :since")
    long countFailedAttemptsByIp(@Param("ip") String ip, @Param("since") LocalDateTime since);
}
