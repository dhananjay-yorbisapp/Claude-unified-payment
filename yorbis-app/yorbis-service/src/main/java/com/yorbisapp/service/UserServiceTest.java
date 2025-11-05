package com.yorbisapp.service;


import com.yorbisapp.entity.UserTest;
import com.yorbisapp.repository.UserRepositoryTest;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceTest {

    private final UserRepositoryTest userRepository;

    public UserServiceTest(UserRepositoryTest userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(value = "userCache", key = "T(com.yorbisapp.service.util.CacheKeyUtil).key('USER', #id)")
    public UserTest getUserById(Long id) {
        System.out.println("Fetching from DB for ID: " + id);
        return userRepository.findById(id).orElse(null);
    }

    @Cacheable(value = "userListCache")
    public List<UserTest> getAllUsers() {
        System.out.println("Fetching all users from DB...");
        return userRepository.findAll();
    }

    @CacheEvict(value = { "userCache", "userListCache" }, allEntries = true)
    public UserTest saveUser(UserTest user) {
        return userRepository.save(user);
    }
}

