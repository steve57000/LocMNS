package edu.steve.java_spring.service.equipment_document;

import edu.steve.java_spring.dao.EquipmentDocumentDao;
import edu.steve.java_spring.model.EquipmentDocument;
import edu.steve.java_spring.model.EquipmentDocumentId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentDocumentServiceImpl implements EquipmentDocumentService {

    private final EquipmentDocumentDao equipmentDocumentDao;

    @Autowired
    public EquipmentDocumentServiceImpl(EquipmentDocumentDao equipmentDocumentDao) {
        this.equipmentDocumentDao = equipmentDocumentDao;
    }

    @Override
    public List<EquipmentDocument> findAllEquipmentDocuments() {
        return equipmentDocumentDao.findAll();
    }

    @Override
    public EquipmentDocument findById(EquipmentDocumentId id) {
        return equipmentDocumentDao.findById(id).orElse(null);
    }

    @Override
    public EquipmentDocument createEquipmentDocument(EquipmentDocument equipmentDocument) {
        return equipmentDocumentDao.save(equipmentDocument);
    }

    @Override
    public EquipmentDocument updateEquipmentDocument(EquipmentDocumentId id, EquipmentDocument equipmentDocument) {
        if (!equipmentDocumentDao.existsById(id)) {
            return null;
        }
        equipmentDocument.setId(id);
        return equipmentDocumentDao.save(equipmentDocument);
    }

    @Override
    public boolean deleteEquipmentDocument(EquipmentDocumentId id) {
        if (!equipmentDocumentDao.existsById(id)) {
            return false;
        }
        equipmentDocumentDao.deleteById(id);
        return true;
    }
}
