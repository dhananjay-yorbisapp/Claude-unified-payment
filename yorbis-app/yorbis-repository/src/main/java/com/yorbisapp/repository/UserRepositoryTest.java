package com.yorbisapp.repository;


import com.yorbisapp.entity.UserTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryTest extends JpaRepository<UserTest, Long> {
}
