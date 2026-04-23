package com.example.service;

import com.example.dto.DemandeServiceRequest;
import com.example.dto.DemandeServiceResponse;
import com.example.dto.ServiceResponse;
import com.example.dto.UserResponse;
import com.example.entity.*;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
public class DemandeServiceService {

    @Autowired
    private DemandeServiceRepository demandeRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ArtisanRepository artisanRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private AvisRepository avisRepository;

    public DemandeServiceResponse createDemande(Long clientId, DemandeServiceRequest request) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        DemandeService demande = new DemandeService();
        demande.setClient(client);
        demande.setService(service);
        demande.setDescription(request.getDescription());
        demande.setStatut("PENDING");

        if (request.getArtisanId() != null) {
            Artisan artisan = artisanRepository.findById(request.getArtisanId())
                    .orElseThrow(() -> new RuntimeException("Artisan not found"));
            demande.setArtisan(artisan);
        }

        DemandeService savedDemande = demandeRepository.save(demande);
        return toDemandeResponse(savedDemande);
    }

    public DemandeServiceResponse updateDemandeStatus(Long demandeId, String newStatus) {
        DemandeService demande = demandeRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Service request not found"));

        demande.setStatut(newStatus);
        DemandeService updatedDemande = demandeRepository.save(demande);
        return toDemandeResponse(updatedDemande);
    }

    public DemandeServiceResponse assignArtisan(Long demandeId, Long artisanId) {
        DemandeService demande = demandeRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Service request not found"));

        Artisan artisan = artisanRepository.findById(artisanId)
                .orElseThrow(() -> new RuntimeException("Artisan not found"));

        demande.setArtisan(artisan);
        demande.setStatut("ACCEPTED");

        DemandeService updatedDemande = demandeRepository.save(demande);
        return toDemandeResponse(updatedDemande);
    }

    public List<DemandeServiceResponse> getDemandesByClient(Long clientId) {
        return demandeRepository.findByClientId(clientId)
                .stream()
                .map(this::toDemandeResponse)
                .collect(Collectors.toList());
    }

    public List<DemandeServiceResponse> getDemandesByArtisan(Long artisanId) {
        return demandeRepository.findByArtisanId(artisanId)
                .stream()
                .map(this::toDemandeResponse)
                .collect(Collectors.toList());
    }

    public List<DemandeServiceResponse> getDemandesByStatus(String status) {
        return demandeRepository.findByStatut(status)
                .stream()
                .map(this::toDemandeResponse)
                .collect(Collectors.toList());
    }

    public DemandeServiceResponse getDemandeById(Long id) {
        DemandeService demande = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service request not found"));
        return toDemandeResponse(demande);
    }

    public void deleteDemande(Long id) {
        demandeRepository.deleteById(id);
    }

    private DemandeServiceResponse toDemandeResponse(DemandeService demande) {
        DemandeServiceResponse response = new DemandeServiceResponse();
        response.setId(demande.getId());
        response.setDescription(demande.getDescription());
        response.setStatut(demande.getStatut());
        response.setCreatedAt(demande.getCreatedAt());
        response.setUpdatedAt(demande.getUpdatedAt());

        // Convert client
        UserResponse clientResponse = new UserResponse();
        clientResponse.setId(demande.getClient().getId());
        clientResponse.setEmail(demande.getClient().getEmail());
        clientResponse.setNom(demande.getClient().getNom());
        response.setClient(clientResponse);

        // Convert artisan if assigned
        if (demande.getArtisan() != null) {
            UserResponse artisanResponse = new UserResponse();
            artisanResponse.setId(demande.getArtisan().getId());
            artisanResponse.setEmail(demande.getArtisan().getEmail());
            artisanResponse.setNom(demande.getArtisan().getNom());
            response.setArtisan(artisanResponse);
        }

        // Convert service
        Service service = demande.getService();
        ServiceResponse serviceResponse = new ServiceResponse();
        serviceResponse.setId(service.getId());
        serviceResponse.setNom(service.getNom());
        serviceResponse.setPrix(service.getPrix());
        response.setService(serviceResponse);

        return response;
    }
}
