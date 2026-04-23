package com.example.controller;

import com.example.dto.CategorieResponse;
import com.example.dto.SousCategorieResponse;
import com.example.service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CategorieController {

    @Autowired
    private CategorieService categorieService;

    @GetMapping
    public ResponseEntity<List<CategorieResponse>> getAllCategories() {
        List<CategorieResponse> categories = categorieService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategorieResponse> getCategory(@PathVariable Long id) {
        CategorieResponse category = categorieService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/{id}/subcategories")
    public ResponseEntity<List<SousCategorieResponse>> getSubcategories(@PathVariable Long id) {
        List<SousCategorieResponse> subcategories = categorieService.getSubcategoriesByCategoryId(id);
        return ResponseEntity.ok(subcategories);
    }
}
