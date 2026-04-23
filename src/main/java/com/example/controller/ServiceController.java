package com.example.controller;

import com.example.dto.ServiceRequest;
import com.example.dto.ServiceResponse;
import com.example.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @GetMapping
    public ResponseEntity<List<ServiceResponse>> getAllServices() {
        List<ServiceResponse> services = serviceService.getAllServices();
        return ResponseEntity.ok(services);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse> getService(@PathVariable Long id) {
        ServiceResponse service = serviceService.getServiceById(id);
        return ResponseEntity.ok(service);
    }

    @GetMapping("/subcategory/{subcategoryId}")
    public ResponseEntity<List<ServiceResponse>> getServicesBySubcategory(@PathVariable Long subcategoryId) {
        List<ServiceResponse> services = serviceService.getServicesBySubcategory(subcategoryId);
        return ResponseEntity.ok(services);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ServiceResponse>> getServicesByCategory(@PathVariable Long categoryId) {
        List<ServiceResponse> services = serviceService.getServicesByCategory(categoryId);
        return ResponseEntity.ok(services);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ServiceResponse>> searchServices(@RequestParam String keyword) {
        List<ServiceResponse> services = serviceService.searchServices(keyword);
        return ResponseEntity.ok(services);
    }

    @GetMapping("/filter/price")
    public ResponseEntity<List<ServiceResponse>> getServicesByPrice(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        List<ServiceResponse> services = serviceService.getServicesByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(services);
    }

    @PostMapping
    public ResponseEntity<ServiceResponse> createService(@Valid @RequestBody ServiceRequest request) {
        try {
            ServiceResponse service = serviceService.createService(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(service);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceResponse> updateService(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequest request) {
        try {
            ServiceResponse service = serviceService.updateService(id, request);
            return ResponseEntity.ok(service);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteService(@PathVariable Long id) {
        try {
            serviceService.deleteService(id);
            return ResponseEntity.ok(new MessageResponse("Service deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }
}
