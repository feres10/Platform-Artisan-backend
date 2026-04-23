package com.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SousCategorieResponse {

    private Long id;
    private String nom;
    private String description;
    private Long categorieId;
}
