package edu.steve.java_spring.service.equipment_issue;

import edu.steve.java_spring.dao.EquipmentIssueDao;
import edu.steve.java_spring.model.EquipmentIssue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EquipmentIssueServiceImpl implements EquipmentIssueService {

    protected EquipmentIssueDao equipmentIssueDao;

    @Autowired
    public EquipmentIssueServiceImpl(EquipmentIssueDao equipmentIssueDao) {
        this.equipmentIssueDao = equipmentIssueDao;
    }

    @Override
    public List<EquipmentIssue> findAllEquipmentIssues() {
        return equipmentIssueDao.findAll();
    }

    @Override
    public EquipmentIssue findEquipmentIssueById(Integer id) {
        Optional<EquipmentIssue> equipmentIssue = equipmentIssueDao.findById(id);
        return equipmentIssue.orElse(null);
    }

    @Override
    public EquipmentIssue createEquipmentIssue(EquipmentIssue equipmentIssue) {
        return equipmentIssueDao.save(equipmentIssue);
    }

    @Override
    public EquipmentIssue updateEquipmentIssue(Integer id, EquipmentIssue equipmentIssue) {
        EquipmentIssue existingIssue = findEquipmentIssueById(id);
        if (existingIssue != null) {
            existingIssue.setStatus(equipmentIssue.getStatus());
            return equipmentIssueDao.save(existingIssue);
        }
        return null;
    }

    @Override
    public boolean deleteEquipmentIssue(Integer id) {
        if (equipmentIssueDao.existsById(id)) {
            equipmentIssueDao.deleteById(id);
            return true;
        }
        return false;
    }
}
