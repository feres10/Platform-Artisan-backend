package com.example.dto;

import lombok.*;
import javax.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServiceRequest {

    @NotBlank(message = "Service name is required")
    private String nom;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin("0.0")
    private Double prix;

    @NotNull(message = "SubCategory ID is required")
    private Long sousCategorieId;

    private String imageUrl;
}
