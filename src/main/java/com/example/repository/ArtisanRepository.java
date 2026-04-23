package com.example.repository;

import com.example.entity.Artisan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtisanRepository extends JpaRepository<Artisan, Long> {
    Optional<Artisan> findByEmail(String email);
    List<Artisan> findBySpecialite(String specialite);
    
    @Query("SELECT a FROM Artisan a WHERE a.enabled = true")
    List<Artisan> findAllEnabled();
}
