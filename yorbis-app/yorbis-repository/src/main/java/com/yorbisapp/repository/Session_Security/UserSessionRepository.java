package com.yorbisapp.repository.Session_Security;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Session_Security.UserSession;

@Repository
public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    Optional<UserSession> findBySessionGuid(String sessionGuid);

    Optional<UserSession> findBySessionTokenHash(String sessionTokenHash);

    List<UserSession> findByUser(User user);

    List<UserSession> findByUserAndIsActiveTrue(User user);

    @Query("SELECT us FROM UserSession us WHERE us.expiresAt <= :now AND us.isActive = true")
    List<UserSession> findExpiredSessions(@Param("now") LocalDateTime now);
}
