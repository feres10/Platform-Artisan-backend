package com.example.repository;

import com.example.entity.Avis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvisRepository extends JpaRepository<Avis, Long> {
    List<Avis> findByArtisanId(Long artisanId);
    List<Avis> findByServiceId(Long serviceId);
    List<Avis> findByClientId(Long clientId);
    
    @Query("SELECT AVG(a.note) FROM Avis a WHERE a.artisan.id = ?1")
    Double getAverageRatingByArtisan(Long artisanId);
    
    @Query("SELECT AVG(a.note) FROM Avis a WHERE a.service.id = ?1")
    Double getAverageRatingByService(Long serviceId);
}
