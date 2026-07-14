package com.example.ticketing.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowUser {
    private String loginName;
    private String displayName;
    private String email;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private String role;

}
