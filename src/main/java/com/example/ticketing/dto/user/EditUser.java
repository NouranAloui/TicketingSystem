package com.example.ticketing.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EditUser {
    private String displayName;
    private String email;
    private Boolean isActive;
    private String role;
}
