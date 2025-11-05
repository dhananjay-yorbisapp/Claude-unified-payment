package com.yorbisapp.repository.OnboardingWorkflow;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;
import com.yorbisapp.entity.OnboardingWorkflow.RfiRequest;


@Repository
public interface RfiRequestRepository extends JpaRepository<RfiRequest, Long> {
    Optional<RfiRequest> findByRfiGuid(String rfiGuid);

    List<RfiRequest> findByParkingStation(ParkingStation parkingStation);

    List<RfiRequest> findByCustomer(User customer);

    List<RfiRequest> findByStatus(RfiRequest.RfiStatus status);

    @Query("SELECT r FROM RfiRequest r WHERE r.status = 'PENDING' ORDER BY r.createdAt ASC")
    List<RfiRequest> findPendingRfis();
}
