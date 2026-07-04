package edu.steve.java_spring.service.equipment;

import edu.steve.java_spring.dao.LoanDao;
import edu.steve.java_spring.dao.EquipmentModelDao; // votre DAO actuel pour Equipment
import edu.steve.java_spring.model.Equipment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    private final EquipmentModelDao equipmentDao;
    private final LoanDao            loanDao;

    @Autowired
    public EquipmentServiceImpl(
          EquipmentModelDao equipmentDao,
          LoanDao            loanDao
    ) {
        this.equipmentDao = equipmentDao;
        this.loanDao      = loanDao;
    }

    @Override
    public List<Equipment> findAll() {
        return equipmentDao.findAll();
    }

    @Override
    public Equipment findById(Integer id) {
        return equipmentDao.findById(id).orElse(null);
    }

    @Override
    public Equipment create(Equipment equipment) {
        return equipmentDao.save(equipment);
    }

    @Override
    public Equipment update(Integer id, Equipment equipment) {
        if (!equipmentDao.existsById(id)) return null;
        equipment.setEquipmentId(id);
        return equipmentDao.save(equipment);
    }

    @Override
    public boolean delete(Integer id) {
        if (!equipmentDao.existsById(id)) return false;
        equipmentDao.deleteById(id);
        return true;
    }

    @Override
    public List<Equipment> findAvailableOn(LocalDateTime date) {
        // 1) IDs des équipements actuellement prêtés
        List<Integer> loanedIds = loanDao.findLoanedEquipmentIds(date);

        // 2) Filtrer la liste complète
        return equipmentDao.findAll().stream()
              .filter(e -> !loanedIds.contains(e.getEquipmentId()))
              .toList();
    }
}
