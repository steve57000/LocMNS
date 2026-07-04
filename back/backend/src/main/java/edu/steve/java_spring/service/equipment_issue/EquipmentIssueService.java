package edu.steve.java_spring.service.equipment_issue;

import edu.steve.java_spring.model.EquipmentIssue;
import java.util.List;

public interface EquipmentIssueService {
    List<EquipmentIssue> findAllEquipmentIssues();
    EquipmentIssue findEquipmentIssueById(Integer id);
    EquipmentIssue createEquipmentIssue(EquipmentIssue equipmentIssue);
    EquipmentIssue updateEquipmentIssue(Integer id, EquipmentIssue equipmentIssue);
    boolean deleteEquipmentIssue(Integer id);
}
