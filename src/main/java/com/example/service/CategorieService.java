package com.example.service;

import com.example.dto.CategorieResponse;
import com.example.dto.SousCategorieResponse;
import com.example.entity.Categorie;
import com.example.entity.SousCategorie;
import com.example.repository.CategorieRepository;
import com.example.repository.SousCategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private SousCategorieRepository sousCategorieRepository;

    public List<CategorieResponse> getAllCategories() {
        return categorieRepository.findAll()
                .stream()
                .map(this::toCategorieResponse)
                .collect(Collectors.toList());
    }

    public CategorieResponse getCategoryById(Long id) {
        Categorie categorie = categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return toCategorieResponse(categorie);
    }

    public List<SousCategorieResponse> getSubcategoriesByCategoryId(Long categoryId) {
        return sousCategorieRepository.findByCategorieId(categoryId)
                .stream()
                .map(this::toSousCategorieResponse)
                .collect(Collectors.toList());
    }

    private CategorieResponse toCategorieResponse(Categorie categorie) {
        CategorieResponse response = new CategorieResponse();
        response.setId(categorie.getId());
        response.setNom(categorie.getNom());
        response.setDescription(categorie.getDescription());
        response.setSousCategories(
                categorie.getSousCategories()
                        .stream()
                        .map(this::toSousCategorieResponse)
                        .collect(Collectors.toList())
        );
        return response;
    }

    private SousCategorieResponse toSousCategorieResponse(SousCategorie sousCategorie) {
        SousCategorieResponse response = new SousCategorieResponse();
        response.setId(sousCategorie.getId());
        response.setNom(sousCategorie.getNom());
        response.setDescription(sousCategorie.getDescription());
        response.setCategorieId(sousCategorie.getCategorie().getId());
        return response;
    }
}
