package com.yorbisapp.api.controller;


import com.yorbisapp.entity.UserTest;
import com.yorbisapp.service.UserServiceTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserControllerTest {

    private final UserServiceTest userService;
    public UserControllerTest(UserServiceTest userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserTest> getUser(@PathVariable("id") Long id ) {
        System.out.println("Fetching user with ID: " + id);
        UserTest user = userService.getUserById(id);
        if (user == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserTest>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping
    public ResponseEntity<UserTest> addUser(@RequestBody UserTest user) {
        return ResponseEntity.ok(userService.saveUser(user));
    }
}
