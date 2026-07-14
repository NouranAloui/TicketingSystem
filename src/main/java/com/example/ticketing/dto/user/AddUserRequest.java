package com.example.ticketing.dto.user;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddUserRequest {
    private String loginName;
    private String password;
    private String displayName;
    private String email;
    private String role; // manager or employee
}
