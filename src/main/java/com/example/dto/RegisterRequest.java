package com.example.dto;

import lombok.*;
import javax.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Name is required")
    private String nom;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{10,}$", message = "Phone must be at least 10 digits")
    private String phone;

    @NotBlank(message = "Role is required")
    private String role; // ADMIN, ARTISAN, CLIENT

    // Client specific
    private String firstName;
    private String lastName;

    // Artisan specific
    private String specialite;
}
