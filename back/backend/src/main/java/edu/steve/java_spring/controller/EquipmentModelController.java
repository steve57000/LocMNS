package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.Equipment;
import edu.steve.java_spring.service.equipment_model.EquipmentModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment-models")
public class EquipmentModelController {

    protected EquipmentModelService equipmentModelService;

    @Autowired
    public EquipmentModelController(EquipmentModelService equipmentModelService) {
        this.equipmentModelService = equipmentModelService;
    }

    // Récupérer tous les modèles
    @GetMapping
    public ResponseEntity<List<Equipment>> getAllModels() {
        List<Equipment> models = equipmentModelService.findAllModels();
        return ResponseEntity.ok(models);
    }

    // Récupérer un modèle par son id
    @GetMapping("/{id}")
    public ResponseEntity<Equipment> getModelById(@PathVariable Integer id) {
        Equipment model = equipmentModelService.findModelById(id);
        if (model == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(model);
    }

    // Créer un nouveau modèle
    @PostMapping
    public ResponseEntity<Equipment> createModel(@RequestBody Equipment model) {
        Equipment createdModel = equipmentModelService.createModel(model);
        return ResponseEntity.ok(createdModel);
    }

    // Mettre à jour un modèle existant
    @PutMapping("/{id}")
    public ResponseEntity<Equipment> updateModel(@PathVariable Integer id, @RequestBody Equipment model) {
        Equipment updatedModel = equipmentModelService.updateModel(id, model);
        if (updatedModel == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedModel);
    }

    // Supprimer un modèle
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModel(@PathVariable Integer id) {
        boolean deleted = equipmentModelService.deleteModel(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
