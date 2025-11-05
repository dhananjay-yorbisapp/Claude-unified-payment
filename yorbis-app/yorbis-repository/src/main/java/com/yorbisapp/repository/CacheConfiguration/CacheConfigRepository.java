package com.yorbisapp.repository.CacheConfiguration;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CacheConfiguration.CacheConfig;


@Repository
public interface CacheConfigRepository extends JpaRepository<CacheConfig, Long> {
    Optional<CacheConfig> findByCacheKeyPattern(String cacheKeyPattern);

    List<CacheConfig> findByCacheType(CacheConfig.CacheType cacheType);

    List<CacheConfig> findByIsActiveTrue();
}
