package com.example.controller;

import com.example.dto.UserResponse;
import com.example.service.ArtisanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/artisans")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ArtisanController {

    @Autowired
    private ArtisanService artisanService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllArtisans() {
        List<UserResponse> artisans = artisanService.getAllArtisans();
        return ResponseEntity.ok(artisans);
    }

    @GetMapping("/enabled")
    public ResponseEntity<List<UserResponse>> getEnabledArtisans() {
        List<UserResponse> artisans = artisanService.getEnabledArtisans();
        return ResponseEntity.ok(artisans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getArtisan(@PathVariable Long id) {
        UserResponse artisan = artisanService.getArtisanById(id);
        return ResponseEntity.ok(artisan);
    }

    @GetMapping("/specialite/{specialite}")
    public ResponseEntity<List<UserResponse>> getArtisansBySpecialite(@PathVariable String specialite) {
        List<UserResponse> artisans = artisanService.getArtisansBySpecialite(specialite);
        return ResponseEntity.ok(artisans);
    }
}
