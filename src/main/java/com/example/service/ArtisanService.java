package com.example.service;

import com.example.dto.UserResponse;
import com.example.entity.Artisan;
import com.example.entity.Avis;
import com.example.repository.ArtisanRepository;
import com.example.repository.AvisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtisanService {

    @Autowired
    private ArtisanRepository artisanRepository;

    @Autowired
    private AvisRepository avisRepository;

    public List<UserResponse> getAllArtisans() {
        return artisanRepository.findAll()
                .stream()
                .map(this::toUserResponse)
                .collect(Collectors.toList());
    }

    public List<UserResponse> getEnabledArtisans() {
        return artisanRepository.findAllEnabled()
                .stream()
                .map(this::toUserResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getArtisanById(Long id) {
        Artisan artisan = artisanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artisan not found"));
        return toUserResponse(artisan);
    }

    public List<UserResponse> getArtisansBySpecialite(String specialite) {
        return artisanRepository.findBySpecialite(specialite)
                .stream()
                .map(this::toUserResponse)
                .collect(Collectors.toList());
    }

    private UserResponse toUserResponse(Artisan artisan) {
        UserResponse response = new UserResponse();
        response.setId(artisan.getId());
        response.setEmail(artisan.getEmail());
        response.setNom(artisan.getNom());
        response.setPhone(artisan.getPhone());
        response.setSpecialite(artisan.getSpecialite());
        response.setRole("ARTISAN");
        response.setEnabled(artisan.getEnabled());
        response.setCreatedAt(artisan.getCreatedAt());
        response.setServiceCount(artisan.getServices().size());

        // Calculate average rating
        Double avgRating = avisRepository.getAverageRatingByArtisan(artisan.getId());
        response.setAverageRating(avgRating != null ? avgRating : 0.0);

        return response;
    }
}
