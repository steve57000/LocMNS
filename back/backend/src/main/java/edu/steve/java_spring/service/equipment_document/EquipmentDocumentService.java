package edu.steve.java_spring.service.equipment_document;

import edu.steve.java_spring.model.EquipmentDocument;
import edu.steve.java_spring.model.EquipmentDocumentId;

import java.util.List;

public interface EquipmentDocumentService {
    List<EquipmentDocument> findAllEquipmentDocuments();
    EquipmentDocument findById(EquipmentDocumentId id);
    EquipmentDocument createEquipmentDocument(EquipmentDocument equipmentDocument);
    EquipmentDocument updateEquipmentDocument(EquipmentDocumentId id, EquipmentDocument equipmentDocument);
    boolean deleteEquipmentDocument(EquipmentDocumentId id);
}
