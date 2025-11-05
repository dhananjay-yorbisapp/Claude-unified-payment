package com.yorbisapp.repository.SystemConfiguration;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.SystemConfiguration.SystemSettings;


@Repository
public interface SystemSettingRepository extends JpaRepository<SystemSettings, Long> {
    Optional<SystemSettings> findBySettingKey(String settingKey);

    List<SystemSettings> findByIsActiveTrue();
}
