package com.example.repository;

import com.example.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findBySousCategorieId(Long sousCategorieId);
    
    @Query("SELECT s FROM Service s WHERE s.sousCategorie.categorie.id = ?1")
    List<Service> findByCategorieId(Long categorieId);
    
    @Query("SELECT s FROM Service s WHERE s.prix BETWEEN ?1 AND ?2")
    List<Service> findByPriceRange(Double minPrice, Double maxPrice);
    
    List<Service> findByNomContainingIgnoreCase(String nom);
}
