package com.yorbisapp.repository.OnboardingWorkflow;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.OnboardingWorkflow.OnboardingHistory;
import com.yorbisapp.entity.OnboardingWorkflow.ParkingStation;


@Repository
public interface OnboardingHistoryRepository extends JpaRepository<OnboardingHistory, Long> {
    List<OnboardingHistory> findByCustomer(User customer);

    List<OnboardingHistory> findByCompany(Company company);

    List<OnboardingHistory> findByParkingStation(ParkingStation parkingStation);

    List<OnboardingHistory> findByAction(OnboardingHistory.OnboardingAction action);

    @Query("SELECT oh FROM OnboardingHistory oh WHERE oh.customer.userId = :customerId ORDER BY oh.performedAt DESC")
    List<OnboardingHistory> findHistoryByCustomerId(@Param("customerId") Long customerId);
}
