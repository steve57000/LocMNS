package edu.steve.java_spring.service.equipment_history;

import edu.steve.java_spring.dao.EquipmentHistoryDao;
import edu.steve.java_spring.model.EquipmentHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentHistoryServiceImpl implements EquipmentHistoryService {


    protected EquipmentHistoryDao equipmentHistoryDao;

    @Autowired
    public EquipmentHistoryServiceImpl(EquipmentHistoryDao equipmentHistoryDao) {
        this.equipmentHistoryDao = equipmentHistoryDao;
    }

    @Override
    public List<EquipmentHistory> findAllHistories() {
        return equipmentHistoryDao.findAll();
    }

    @Override
    public EquipmentHistory findHistoryById(Integer id) {
        return equipmentHistoryDao.findById(id).orElse(null);
    }

    @Override
    public EquipmentHistory createHistory(EquipmentHistory history) {
        return equipmentHistoryDao.save(history);
    }

    @Override
    public EquipmentHistory updateHistory(Integer id, EquipmentHistory history) {
        if (!equipmentHistoryDao.existsById(id)) return null;
        history.setHistoryId(id);
        return equipmentHistoryDao.save(history);
    }

    @Override
    public boolean deleteHistory(Integer id) {
        if (!equipmentHistoryDao.existsById(id)) return false;
        equipmentHistoryDao.deleteById(id);
        return true;
    }
}
