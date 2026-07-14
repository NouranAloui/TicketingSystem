package com.example.ticketing.dto.kiosk;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTicketRequest {
    @NotNull(message = "serviceId is required")
    private Integer serviceId;

    @NotBlank
    @Pattern(regexp = "^\\+?[0-9]{11,13}$", message = "Phone number must be 11 digits")
    private String phoneNumber;
}
