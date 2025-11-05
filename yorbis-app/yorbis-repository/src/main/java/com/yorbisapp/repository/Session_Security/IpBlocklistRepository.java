package com.yorbisapp.repository.Session_Security;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Session_Security.IpBlocklist;

@Repository
public interface IpBlocklistRepository extends JpaRepository<IpBlocklist, Long> {
    Optional<IpBlocklist> findByIpAddressAndIsActiveTrue(String ipAddress);

    List<IpBlocklist> findByIsActiveTrue();

    @Query("SELECT ib FROM IpBlocklist ib WHERE ib.blockedUntil IS NOT NULL AND ib.blockedUntil <= :now")
    List<IpBlocklist> findExpiredBlocks(@Param("now") LocalDateTime now);
}
