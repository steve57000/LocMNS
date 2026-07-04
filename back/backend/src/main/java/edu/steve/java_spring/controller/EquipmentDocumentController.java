package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.EquipmentDocument;
import edu.steve.java_spring.model.EquipmentDocumentId;
import edu.steve.java_spring.service.equipment_document.EquipmentDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment-documents")
public class EquipmentDocumentController {

    protected EquipmentDocumentService equipmentDocumentService;

    @Autowired
    public EquipmentDocumentController(EquipmentDocumentService equipmentDocumentService) {
        this.equipmentDocumentService = equipmentDocumentService;
    }

    @GetMapping
    public ResponseEntity<List<EquipmentDocument>> getAllEquipmentDocuments() {
        List<EquipmentDocument> list = equipmentDocumentService.findAllEquipmentDocuments();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{documentId}/{equipmentModelId}")
    public ResponseEntity<EquipmentDocument> getEquipmentDocumentById(
            @PathVariable Integer documentId,
            @PathVariable Integer equipmentModelId) {
        EquipmentDocumentId id = new EquipmentDocumentId(documentId, equipmentModelId);
        EquipmentDocument equipmentDocument = equipmentDocumentService.findById(id);
        if (equipmentDocument == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(equipmentDocument);
    }

    @PostMapping
    public ResponseEntity<EquipmentDocument> createEquipmentDocument(@RequestBody EquipmentDocument equipmentDocument) {
        EquipmentDocument created = equipmentDocumentService.createEquipmentDocument(equipmentDocument);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{documentId}/{equipmentModelId}")
    public ResponseEntity<EquipmentDocument> updateEquipmentDocument(
            @PathVariable Integer documentId,
            @PathVariable Integer equipmentModelId,
            @RequestBody EquipmentDocument equipmentDocument) {
        EquipmentDocumentId id = new EquipmentDocumentId(documentId, equipmentModelId);
        EquipmentDocument updated = equipmentDocumentService.updateEquipmentDocument(id, equipmentDocument);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{documentId}/{equipmentModelId}")
    public ResponseEntity<Void> deleteEquipmentDocument(
            @PathVariable Integer documentId,
            @PathVariable Integer equipmentModelId) {
        EquipmentDocumentId id = new EquipmentDocumentId(documentId, equipmentModelId);
        boolean deleted = equipmentDocumentService.deleteEquipmentDocument(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
