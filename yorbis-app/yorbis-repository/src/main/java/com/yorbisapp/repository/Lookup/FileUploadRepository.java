package com.yorbisapp.repository.Lookup;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Lookup.FileUpload;


@Repository
public interface FileUploadRepository extends JpaRepository<FileUpload, Long> {
    Optional<FileUpload> findByFileGuid(String fileGuid);

    List<FileUpload> findByUser(User user);

    List<FileUpload> findByUploadPurpose(FileUpload.UploadPurpose purpose);

    @Query("SELECT fu FROM FileUpload fu WHERE fu.relatedEntityType = :entityType AND fu.relatedEntityId = :entityId")
    List<FileUpload> findByRelatedEntity(@Param("entityType") String entityType, @Param("entityId") Long entityId);
}
