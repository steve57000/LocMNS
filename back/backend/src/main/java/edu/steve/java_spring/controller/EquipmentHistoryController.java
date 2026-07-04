package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.EquipmentHistory;
import edu.steve.java_spring.service.equipment_history.EquipmentHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/equipment-histories")
public class EquipmentHistoryController {

    protected EquipmentHistoryService historyService;

    @Autowired
    public EquipmentHistoryController(EquipmentHistoryService historyService) {
        this.historyService = historyService;
    }

    // Récupérer tous les historiques d'équipement
    @GetMapping
    public ResponseEntity<List<EquipmentHistory>> getAllHistories() {
        List<EquipmentHistory> histories = historyService.findAllHistories();
        return ResponseEntity.ok(histories);
    }

    // Récupérer un historique par son id
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentHistory> getHistoryById(@PathVariable Integer id) {
        EquipmentHistory history = historyService.findHistoryById(id);
        if (history == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(history);
    }

    // Créer un nouvel historique
    @PostMapping
    public ResponseEntity<EquipmentHistory> createHistory(@RequestBody EquipmentHistory history) {
        EquipmentHistory createdHistory = historyService.createHistory(history);
        return ResponseEntity.ok(createdHistory);
    }

    // Mettre à jour un historique existant
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentHistory> updateHistory(@PathVariable Integer id, @RequestBody EquipmentHistory history) {
        EquipmentHistory updatedHistory = historyService.updateHistory(id, history);
        if (updatedHistory == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedHistory);
    }

    // Supprimer un historique
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistory(@PathVariable Integer id) {
        boolean deleted = historyService.deleteHistory(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
