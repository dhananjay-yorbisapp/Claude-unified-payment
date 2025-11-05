package com.yorbisapp.repository.ApiKeyManagement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.ApiKeyManagement.ApiKey;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;

@Repository
public interface ApiKeyRepository extends JpaRepository<ApiKey, Long> {
    Optional<ApiKey> findByApiKeyGuid(String apiKeyGuid);

    Optional<ApiKey> findByApiKeyHash(String apiKeyHash);

    List<ApiKey> findByCustomer(User customer);

    List<ApiKey> findByCompany(Company company);

    List<ApiKey> findByIsActiveTrue();

    @Query("SELECT ak FROM ApiKey ak WHERE ak.expiresAt IS NOT NULL AND ak.expiresAt <= :expiryDate AND ak.isActive = true")
    List<ApiKey> findExpiringKeys(@Param("expiryDate") LocalDateTime expiryDate);
}
