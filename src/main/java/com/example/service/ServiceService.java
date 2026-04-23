package com.example.service;

import com.example.dto.ServiceRequest;
import com.example.dto.ServiceResponse;
import com.example.dto.SousCategorieResponse;
import com.example.entity.Service;
import com.example.entity.SousCategorie;
import com.example.repository.AvisRepository;
import com.example.repository.ServiceRepository;
import com.example.repository.SousCategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private SousCategorieRepository sousCategorieRepository;

    @Autowired
    private AvisRepository avisRepository;

    public List<ServiceResponse> getAllServices() {
        return serviceRepository.findAll()
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    public ServiceResponse getServiceById(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
        return toServiceResponse(service);
    }

    public List<ServiceResponse> getServicesBySubcategory(Long subcategoryId) {
        return serviceRepository.findBySousCategorieId(subcategoryId)
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    public List<ServiceResponse> getServicesByCategory(Long categoryId) {
        return serviceRepository.findByCategorieId(categoryId)
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    public List<ServiceResponse> searchServices(String keyword) {
        return serviceRepository.findByNomContainingIgnoreCase(keyword)
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    public List<ServiceResponse> getServicesByPriceRange(Double minPrice, Double maxPrice) {
        return serviceRepository.findByPriceRange(minPrice, maxPrice)
                .stream()
                .map(this::toServiceResponse)
                .collect(Collectors.toList());
    }

    public ServiceResponse createService(ServiceRequest request) {
        SousCategorie sousCategorie = sousCategorieRepository.findById(request.getSousCategorieId())
                .orElseThrow(() -> new RuntimeException("Subcategory not found"));

        Service service = new Service();
        service.setNom(request.getNom());
        service.setDescription(request.getDescription());
        service.setPrix(request.getPrix());
        service.setSousCategorie(sousCategorie);
        service.setImageUrl(request.getImageUrl());

        Service savedService = serviceRepository.save(service);
        return toServiceResponse(savedService);
    }

    public ServiceResponse updateService(Long id, ServiceRequest request) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        if (request.getSousCategorieId() != null) {
            SousCategorie sousCategorie = sousCategorieRepository.findById(request.getSousCategorieId())
                    .orElseThrow(() -> new RuntimeException("Subcategory not found"));
            service.setSousCategorie(sousCategorie);
        }

        service.setNom(request.getNom());
        service.setDescription(request.getDescription());
        service.setPrix(request.getPrix());
        service.setImageUrl(request.getImageUrl());

        Service updatedService = serviceRepository.save(service);
        return toServiceResponse(updatedService);
    }

    public void deleteService(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
        serviceRepository.delete(service);
    }

    private ServiceResponse toServiceResponse(Service service) {
        ServiceResponse response = new ServiceResponse();
        response.setId(service.getId());
        response.setNom(service.getNom());
        response.setDescription(service.getDescription());
        response.setPrix(service.getPrix());
        response.setImageUrl(service.getImageUrl());
        response.setCreatedAt(service.getCreatedAt());
        response.setUpdatedAt(service.getUpdatedAt());

        // Set subcategory
        SousCategorieResponse subResponse = new SousCategorieResponse();
        subResponse.setId(service.getSousCategorie().getId());
        subResponse.setNom(service.getSousCategorie().getNom());
        subResponse.setDescription(service.getSousCategorie().getDescription());
        subResponse.setCategorieId(service.getSousCategorie().getCategorie().getId());
        response.setSousCategorie(subResponse);

        // Calculate average rating
        Double avgRating = avisRepository.getAverageRatingByService(service.getId());
        response.setAverageRating(avgRating != null ? avgRating : 0.0);
        response.setReviewCount(service.getAvis().size());

        return response;
    }
}
