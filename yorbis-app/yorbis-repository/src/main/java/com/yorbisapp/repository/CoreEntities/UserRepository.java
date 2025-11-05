package com.yorbisapp.repository.CoreEntities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.CoreEntities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    Optional<User> findByUserGuid(String userGuid);

    Optional<User> findByEmailIgnoreCase(String email);

    Optional<User> findByEmailAndStatus(String email, User.UserStatus status);

    boolean existsByEmailIgnoreCase(String email);

    List<User> findByUserType(User.UserType userType);

    List<User> findByStatus(User.UserStatus status);

    @Query("SELECT u FROM User u WHERE u.lastLoginAt >= :date")
    List<User> findActiveUsersSince(@Param("date") LocalDateTime date);

     Optional<User> findByEmailIgnoreCaseAndCompanyMappingsCompanyCompanyId(String email, Long companyId);
}
