package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.EquipmentCategory;

import edu.steve.java_spring.service.equipment_category.EquipmentCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class EquipmentCategoryController {

    protected EquipmentCategoryService equipmentCategoryService;

    @Autowired
    public EquipmentCategoryController(EquipmentCategoryService equipmentCategoryService) {
        this.equipmentCategoryService = equipmentCategoryService;
    }

    // Récupérer toutes les catégories
    @GetMapping
    public ResponseEntity<List<EquipmentCategory>> getAllCategories() {
        List<EquipmentCategory> categories = equipmentCategoryService.findAllCategories();
        return ResponseEntity.ok(categories);
    }

    // Récupérer une catégorie par son id
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentCategory> getCategoryById(@PathVariable Integer id) {
        EquipmentCategory category = equipmentCategoryService.findCategoryById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    // Créer une nouvelle catégorie
    @PostMapping
    public ResponseEntity<EquipmentCategory> createCategory(@RequestBody EquipmentCategory category) {
        EquipmentCategory createdCategory = equipmentCategoryService.createCategory(category);
        return ResponseEntity.ok(createdCategory);
    }

    // Mettre à jour une catégorie existante
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentCategory> updateCategory(@PathVariable Integer id, @RequestBody EquipmentCategory category) {
        EquipmentCategory updatedCategory = equipmentCategoryService.updateCategory(id, category);
        if (updatedCategory == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCategory);
    }

    // Supprimer une catégorie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Integer id) {
        boolean deleted = equipmentCategoryService.deleteCategory(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

