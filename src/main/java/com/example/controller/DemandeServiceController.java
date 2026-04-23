package com.example.controller;

import com.example.dto.DemandeServiceRequest;
import com.example.dto.DemandeServiceResponse;
import com.example.service.DemandeServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/demandes")
@CrossOrigin(origins = "*", maxAge = 3600)
public class DemandeServiceController {

    @Autowired
    private DemandeServiceService demandeService;

    @PostMapping
    public ResponseEntity<DemandeServiceResponse> createDemande(
            @RequestParam Long clientId,
            @Valid @RequestBody DemandeServiceRequest request) {
        try {
            DemandeServiceResponse demande = demandeService.createDemande(clientId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(demande);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<DemandeServiceResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            DemandeServiceResponse demande = demandeService.updateDemandeStatus(id, status);
            return ResponseEntity.ok(demande);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<DemandeServiceResponse> assignArtisan(
            @PathVariable Long id,
            @RequestParam Long artisanId) {
        try {
            DemandeServiceResponse demande = demandeService.assignArtisan(id, artisanId);
            return ResponseEntity.ok(demande);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<DemandeServiceResponse>> getDemandesByClient(@PathVariable Long clientId) {
        List<DemandeServiceResponse> demandes = demandeService.getDemandesByClient(clientId);
        return ResponseEntity.ok(demandes);
    }

    @GetMapping("/artisan/{artisanId}")
    public ResponseEntity<List<DemandeServiceResponse>> getDemandesByArtisan(@PathVariable Long artisanId) {
        List<DemandeServiceResponse> demandes = demandeService.getDemandesByArtisan(artisanId);
        return ResponseEntity.ok(demandes);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DemandeServiceResponse>> getDemandesByStatus(@PathVariable String status) {
        List<DemandeServiceResponse> demandes = demandeService.getDemandesByStatus(status);
        return ResponseEntity.ok(demandes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DemandeServiceResponse> getDemande(@PathVariable Long id) {
        DemandeServiceResponse demande = demandeService.getDemandeById(id);
        return ResponseEntity.ok(demande);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDemande(@PathVariable Long id) {
        try {
            demandeService.deleteDemande(id);
            return ResponseEntity.ok(new MessageResponse("Service request deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }
}
