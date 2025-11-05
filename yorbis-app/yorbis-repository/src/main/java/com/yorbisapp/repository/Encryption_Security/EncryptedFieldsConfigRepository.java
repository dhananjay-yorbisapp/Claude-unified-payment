package com.yorbisapp.repository.Encryption_Security;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Encryption_Security.EncryptedFieldsConfig;


@Repository
public interface EncryptedFieldsConfigRepository extends JpaRepository<EncryptedFieldsConfig, Long> {
    Optional<EncryptedFieldsConfig> findByTableNameAndColumnName(String tableName, String columnName);

    List<EncryptedFieldsConfig> findByTableName(String tableName);

    List<EncryptedFieldsConfig> findByIsActiveTrue();
}
