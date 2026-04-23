package com.example.repository;

import com.example.entity.DemandeService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeServiceRepository extends JpaRepository<DemandeService, Long> {
    List<DemandeService> findByClientId(Long clientId);
    List<DemandeService> findByArtisanId(Long artisanId);
    List<DemandeService> findByStatut(String statut);
    
    @Query("SELECT d FROM DemandeService d WHERE d.client.id = ?1 AND d.statut = ?2")
    List<DemandeService> findByClientAndStatut(Long clientId, String statut);
    
    @Query("SELECT d FROM DemandeService d WHERE d.artisan.id = ?1 AND d.statut = ?2")
    List<DemandeService> findByArtisanAndStatut(Long artisanId, String statut);
}
