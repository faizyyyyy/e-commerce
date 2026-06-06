package com.faiz.ecommerce_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "password is required")
    @Size(min=6,message = "password must be atleast 6 characters")
    private String password;
}
