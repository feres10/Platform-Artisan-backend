package com.example.repository;

import com.example.entity.SousCategorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SousCategorieRepository extends JpaRepository<SousCategorie, Long> {
    List<SousCategorie> findByCategorieId(Long categorieId);
    Optional<SousCategorie> findByNom(String nom);
}
