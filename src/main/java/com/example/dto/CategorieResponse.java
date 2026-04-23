package com.example.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategorieResponse {

    private Long id;
    private String nom;
    private String description;
    private List<SousCategorieResponse> sousCategories;
}
