package com.yorbisapp.repository.OnboardingWorkflow;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.OnboardingWorkflow.OnboardingDocument;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;


@Repository
public interface OnboardingDocumentRepository extends JpaRepository<OnboardingDocument, Long> {
    Optional<OnboardingDocument> findByDocumentGuid(String documentGuid);

    List<OnboardingDocument> findByParkingStation(ParkingStation parkingStation);

    List<OnboardingDocument> findByVerificationStatus(OnboardingDocument.VerificationStatus status);

    List<OnboardingDocument> findByParkingStationAndDocumentType(ParkingStation parkingStation,
            OnboardingDocument.DocumentType type);

    @Query("SELECT od FROM OnboardingDocument od WHERE od.parkingStation.parkingId = :parkingId AND od.isVerified = true")
    List<OnboardingDocument> findVerifiedDocumentsByParking(@Param("parkingId") Long parkingId);
}
