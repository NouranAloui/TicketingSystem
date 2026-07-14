package com.example.ticketing.controller;


import com.example.ticketing.dto.user.AddUserRequest;
import com.example.ticketing.dto.user.EditUser;
import com.example.ticketing.dto.user.ShowUser;

import com.example.ticketing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<ShowUser>> setAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createUser(@RequestBody AddUserRequest user) {
        userService.createUser(user);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("message", "User created successfully"));
    }

    @PutMapping("/{loginName}")
    public ResponseEntity<Map<String, String>> updateUser(@PathVariable String loginName,
                                                 @RequestBody EditUser user) {
        userService.updateUser(loginName, user);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("message", "User updated successfully"));
    }

}