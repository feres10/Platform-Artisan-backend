package com.example.service;

import com.example.dto.AvisRequest;
import com.example.dto.AvisResponse;
import com.example.dto.UserResponse;
import com.example.entity.Artisan;
import com.example.entity.Avis;
import com.example.entity.Client;
import com.example.entity.Service;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
public class AvisService {

    @Autowired
    private AvisRepository avisRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ArtisanRepository artisanRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    public AvisResponse createAvis(Long clientId, AvisRequest request) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Artisan artisan = artisanRepository.findById(request.getArtisanId())
                .orElseThrow(() -> new RuntimeException("Artisan not found"));

        Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        Avis avis = new Avis();
        avis.setClient(client);
        avis.setArtisan(artisan);
        avis.setService(service);
        avis.setNote(request.getNote());
        avis.setCommentaire(request.getCommentaire());

        Avis savedAvis = avisRepository.save(avis);
        return toAvisResponse(savedAvis);
    }

    public List<AvisResponse> getAvisByArtisan(Long artisanId) {
        return avisRepository.findByArtisanId(artisanId)
                .stream()
                .map(this::toAvisResponse)
                .collect(Collectors.toList());
    }

    public List<AvisResponse> getAvisByService(Long serviceId) {
        return avisRepository.findByServiceId(serviceId)
                .stream()
                .map(this::toAvisResponse)
                .collect(Collectors.toList());
    }

    public List<AvisResponse> getAvisByClient(Long clientId) {
        return avisRepository.findByClientId(clientId)
                .stream()
                .map(this::toAvisResponse)
                .collect(Collectors.toList());
    }

    public Double getAverageRatingByArtisan(Long artisanId) {
        Double avg = avisRepository.getAverageRatingByArtisan(artisanId);
        return avg != null ? avg : 0.0;
    }

    public Double getAverageRatingByService(Long serviceId) {
        Double avg = avisRepository.getAverageRatingByService(serviceId);
        return avg != null ? avg : 0.0;
    }

    public AvisResponse getAvisById(Long id) {
        Avis avis = avisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        return toAvisResponse(avis);
    }

    public void deleteAvis(Long id) {
        avisRepository.deleteById(id);
    }

    private AvisResponse toAvisResponse(Avis avis) {
        AvisResponse response = new AvisResponse();
        response.setId(avis.getId());
        response.setNote(avis.getNote());
        response.setCommentaire(avis.getCommentaire());
        response.setCreatedAt(avis.getCreatedAt());

        // Convert client
        UserResponse clientResponse = new UserResponse();
        clientResponse.setId(avis.getClient().getId());
        clientResponse.setEmail(avis.getClient().getEmail());
        clientResponse.setNom(avis.getClient().getNom());
        response.setClient(clientResponse);

        // Convert artisan
        UserResponse artisanResponse = new UserResponse();
        artisanResponse.setId(avis.getArtisan().getId());
        artisanResponse.setEmail(avis.getArtisan().getEmail());
        artisanResponse.setNom(avis.getArtisan().getNom());
        response.setArtisan(artisanResponse);

        // Convert service
        Service service = avis.getService();
        com.example.dto.ServiceResponse serviceResponse = new com.example.dto.ServiceResponse();
        serviceResponse.setId(service.getId());
        serviceResponse.setNom(service.getNom());
        response.setService(serviceResponse);

        return response;
    }
}
