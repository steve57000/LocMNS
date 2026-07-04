package edu.steve.java_spring.service.equipment_model;

import edu.steve.java_spring.dao.EquipmentModelDao;
import edu.steve.java_spring.model.Equipment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentModelServiceImpl implements EquipmentModelService {

    private final EquipmentModelDao equipmentModelDao;

    @Autowired
    public EquipmentModelServiceImpl(EquipmentModelDao equipmentModelDao) {
        this.equipmentModelDao = equipmentModelDao;
    }

    @Override
    public List<Equipment> findAllModels() {
        return equipmentModelDao.findAll();
    }

    @Override
    public Equipment findModelById(Integer id) {
        return equipmentModelDao.findById(id).orElse(null);
    }

    @Override
    public Equipment createModel(Equipment model) {
        return equipmentModelDao.save(model);
    }

    @Override
    public Equipment updateModel(Integer id, Equipment model) {
        Optional<Equipment> opt = equipmentModelDao.findById(id);
        if (opt.isPresent()) {
            Equipment existing = opt.get();
            existing.setName(model.getName());
            existing.setWarrantyExpiry(model.getWarrantyExpiry());
            existing.setPurchaseDate(model.getPurchaseDate());
            // si nécessaire, gérez aussi les relations :
            // existing.setLocation(model.getLocation());
            //existing.setEquipmentCategory(model.getEquipmentCategory());
            //existing.setEquipmentIssue(model.getEquipmentIssue());
            return equipmentModelDao.save(existing);
        }
        return null;
    }

    @Override
    public boolean deleteModel(Integer id) {
        if (equipmentModelDao.existsById(id)) {
            equipmentModelDao.deleteById(id);
            return true;
        }
        return false;
    }
}
