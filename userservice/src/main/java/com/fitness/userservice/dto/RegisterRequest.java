package com.fitness.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Email required")
    @Email(message = "Bad format")
    private String email;
    @NotBlank(message = "Password required")
    @Size(min = 6, message = "Password must be of at least 6 character")
    private String password;
    private String firstname;
    private String lastname;
}
