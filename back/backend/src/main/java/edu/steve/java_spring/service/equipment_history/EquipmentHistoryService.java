package edu.steve.java_spring.service.equipment_history;

import edu.steve.java_spring.model.EquipmentHistory;
import java.util.List;

public interface EquipmentHistoryService {
    List<EquipmentHistory> findAllHistories();
    EquipmentHistory findHistoryById(Integer id);
    EquipmentHistory createHistory(EquipmentHistory history);
    EquipmentHistory updateHistory(Integer id, EquipmentHistory history);
    boolean deleteHistory(Integer id);
}
