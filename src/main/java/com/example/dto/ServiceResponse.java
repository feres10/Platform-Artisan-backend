package com.example.dto;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServiceResponse {

    private Long id;
    private String nom;
    private String description;
    private Double prix;
    private String imageUrl;
    private SousCategorieResponse sousCategorie;
    private Double averageRating;
    private Integer reviewCount;
    private Date createdAt;
    private Date updatedAt;
}
