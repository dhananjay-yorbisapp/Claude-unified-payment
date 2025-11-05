package com.yorbisapp.repository.OnboardingWorkflow;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;

@Repository
public interface ParkingStationRepository extends JpaRepository<ParkingStation, Long> {
    Optional<ParkingStation> findByParkingGuid(String parkingGuid);

    List<ParkingStation> findByCustomer(User customer);

    List<ParkingStation> findBySubmissionStatus(ParkingStation.SubmissionStatus status, Pageable pageable);

    List<ParkingStation> findByAssignedProvider(PaymentProvider provider);

    Page<ParkingStation> findBySubmissionStatusOrderBySubmittedAtDesc(ParkingStation.SubmissionStatus status,
            Pageable pageable);

    @Query("SELECT ps FROM ParkingStation ps WHERE ps.submissionStatus = 'SUBMITTED' AND ps.submittedAt <= :expiryDate")
    List<ParkingStation> findPendingExpired(@Param("expiryDate") LocalDateTime expiryDate);
}