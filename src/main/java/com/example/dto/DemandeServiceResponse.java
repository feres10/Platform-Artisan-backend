package com.example.dto;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DemandeServiceResponse {

    private Long id;
    private String description;
    private String statut;
    private UserResponse client;
    private UserResponse artisan;
    private ServiceResponse service;
    private Date createdAt;
    private Date updatedAt;
}
