package com.yorbisapp.repository.Encryption_Security;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.Encryption_Security.EncryptionKey;


@Repository
public interface EncryptionKeyRepository extends JpaRepository<EncryptionKey, Long> {
    Optional<EncryptionKey> findByKeyGuid(String keyGuid);

    List<EncryptionKey> findByKeyPurpose(EncryptionKey.KeyPurpose purpose);

    List<EncryptionKey> findByIsActiveTrue();

    Optional<EncryptionKey> findTopByKeyPurposeAndIsActiveTrueOrderByCreatedAtDesc(EncryptionKey.KeyPurpose purpose);
}
