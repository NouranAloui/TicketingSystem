package com.example.ticketing.service;

import com.example.ticketing.dto.user.AddUserRequest;
import com.example.ticketing.dto.user.EditUser;
import com.example.ticketing.dto.user.ShowUser;
import com.example.ticketing.entities.User;
import com.example.ticketing.enums.UserRole;
import com.example.ticketing.exceptions.UserAlreadyExistsException;
import com.example.ticketing.exceptions.UserNotFound;
import com.example.ticketing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public List<ShowUser> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(user -> new ShowUser(
                        user.getLoginName(),
                        user.getDisplayName(),
                        user.getEmail(),
                        user.getIsActive(),
                        user.getCreatedAt(),
                        user.getRole().name()
                ))
                .toList();
    }

    public void createUser(AddUserRequest user) {
        // Check if user with the same login name already exists
        if (userRepository.existsByLoginName(user.getLoginName())) {
            throw new UserAlreadyExistsException("User with login name " +
                    user.getLoginName() + " already exists");
        }
        //check unique email
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("User with email " +
                    user.getEmail() + " already exists");
        }
        var newUser = User.builder()
                .loginName(user.getLoginName())
                .passwordHash(passwordEncoder.encode(user.getPassword()))
                .email(user.getEmail())
                .displayName(user.getDisplayName())
                .role(UserRole.valueOf(user.getRole()))
                .displayName(user.getDisplayName())
                .build();

        userRepository.save(newUser);
    }

    public void updateUser(String loginName, EditUser editUser) {
        User existingUser = userRepository.findByLoginName(loginName)
                .orElseThrow(() -> new UserNotFound("User not found with login name: " + loginName));

        if (editUser.getDisplayName() != null) {
            existingUser.setDisplayName(editUser.getDisplayName());
        }

        if (editUser.getEmail() != null) {
            existingUser.setEmail(editUser.getEmail());
        }

        if (editUser.getIsActive() != null) {
            existingUser.setIsActive(editUser.getIsActive());
        }

        if (editUser.getRole() != null) {
            existingUser.setRole(UserRole.valueOf(editUser.getRole()));
        }


        userRepository.save(existingUser);
    }
}