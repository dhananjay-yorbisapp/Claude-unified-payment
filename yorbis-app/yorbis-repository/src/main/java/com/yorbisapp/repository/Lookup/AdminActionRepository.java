package com.yorbisapp.repository.Lookup;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Lookup.AdminAction;

@Repository
public interface AdminActionRepository extends JpaRepository<AdminAction, Long> {
    List<AdminAction> findByAdminUser(User adminUser);

    List<AdminAction> findByTargetEntityTypeAndTargetEntityId(String entityType, Long entityId);

    Page<AdminAction> findByPerformedAtBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);
}