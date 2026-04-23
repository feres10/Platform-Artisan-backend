package com.example.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String email;
    private String nom;
    private String phone;
    private String role;
    private Boolean enabled;
    private Date createdAt;

    // Client specific
    private String firstName;
    private String lastName;

    // Artisan specific
    private String specialite;
    private Integer serviceCount;
    private Double averageRating;
}
