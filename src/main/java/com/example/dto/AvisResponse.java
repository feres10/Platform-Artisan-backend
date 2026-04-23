package com.example.dto;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AvisResponse {

    private Long id;
    private Integer note;
    private String commentaire;
    private UserResponse client;
    private UserResponse artisan;
    private ServiceResponse service;
    private Date createdAt;
}
