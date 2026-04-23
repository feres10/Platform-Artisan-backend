package com.example.controller;

import com.example.dto.AvisRequest;
import com.example.dto.AvisResponse;
import com.example.service.AvisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/avis")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AvisController {

    @Autowired
    private AvisService avisService;

    @PostMapping
    public ResponseEntity<AvisResponse> createAvis(
            @RequestParam Long clientId,
            @Valid @RequestBody AvisRequest request) {
        try {
            AvisResponse avis = avisService.createAvis(clientId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(avis);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/artisan/{artisanId}")
    public ResponseEntity<List<AvisResponse>> getAvisByArtisan(@PathVariable Long artisanId) {
        List<AvisResponse> avis = avisService.getAvisByArtisan(artisanId);
        return ResponseEntity.ok(avis);
    }

    @GetMapping("/service/{serviceId}")
    public ResponseEntity<List<AvisResponse>> getAvisByService(@PathVariable Long serviceId) {
        List<AvisResponse> avis = avisService.getAvisByService(serviceId);
        return ResponseEntity.ok(avis);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<AvisResponse>> getAvisByClient(@PathVariable Long clientId) {
        List<AvisResponse> avis = avisService.getAvisByClient(clientId);
        return ResponseEntity.ok(avis);
    }

    @GetMapping("/rating/artisan/{artisanId}")
    public ResponseEntity<Double> getArtisanRating(@PathVariable Long artisanId) {
        Double rating = avisService.getAverageRatingByArtisan(artisanId);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/rating/service/{serviceId}")
    public ResponseEntity<Double> getServiceRating(@PathVariable Long serviceId) {
        Double rating = avisService.getAverageRatingByService(serviceId);
        return ResponseEntity.ok(rating);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvisResponse> getAvis(@PathVariable Long id) {
        AvisResponse avis = avisService.getAvisById(id);
        return ResponseEntity.ok(avis);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAvis(@PathVariable Long id) {
        try {
            avisService.deleteAvis(id);
            return ResponseEntity.ok(new MessageResponse("Review deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }
}
