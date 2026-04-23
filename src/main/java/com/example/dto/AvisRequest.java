package com.example.dto;

import lombok.*;
import javax.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AvisRequest {

    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be between 1 and 5")
    @Max(value = 5, message = "Rating must be between 1 and 5")
    private Integer note;

    @NotBlank(message = "Comment is required")
    private String commentaire;

    @NotNull(message = "Artisan ID is required")
    private Long artisanId;

    @NotNull(message = "Service ID is required")
    private Long serviceId;
}
