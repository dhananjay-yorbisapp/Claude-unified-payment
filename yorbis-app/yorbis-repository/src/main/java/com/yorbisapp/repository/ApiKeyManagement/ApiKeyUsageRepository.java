package com.yorbisapp.repository.ApiKeyManagement;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.ApiKeyManagement.ApiKey;
import com.yorbisapp.entity.ApiKeyManagement.ApiKeyUsage;


@Repository
public interface ApiKeyUsageRepository extends JpaRepository<ApiKeyUsage, Long> {
    List<ApiKeyUsage> findByApiKey(ApiKey apiKey);

    List<ApiKeyUsage> findByApiKeyAndUsageDate(ApiKey apiKey, LocalDate usageDate);

    @Query("SELECT aku FROM ApiKeyUsage aku WHERE aku.apiKey.keyId = :keyId AND aku.usageDate BETWEEN :start AND :end")
    List<ApiKeyUsage> findUsageByKeyAndDateRange(@Param("keyId") Long keyId, @Param("start") LocalDate start,
            @Param("end") LocalDate end);
}
