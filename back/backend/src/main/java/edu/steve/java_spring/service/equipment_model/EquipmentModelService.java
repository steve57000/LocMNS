package edu.steve.java_spring.service.equipment_model;

import edu.steve.java_spring.model.Equipment;
import java.util.List;

public interface EquipmentModelService {
    List<Equipment> findAllModels();
    Equipment findModelById(Integer id);
    Equipment createModel(Equipment model);
    Equipment updateModel(Integer id, Equipment model);
    boolean deleteModel(Integer id);
}
