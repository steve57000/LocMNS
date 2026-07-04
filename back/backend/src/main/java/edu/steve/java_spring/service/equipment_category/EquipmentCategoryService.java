package edu.steve.java_spring.service.equipment_category;

import edu.steve.java_spring.model.EquipmentCategory;
import java.util.List;

public interface EquipmentCategoryService {
    List<EquipmentCategory> findAllCategories();
    EquipmentCategory findCategoryById(Integer id);
    EquipmentCategory createCategory(EquipmentCategory category);
    EquipmentCategory updateCategory(Integer id, EquipmentCategory category);
    boolean deleteCategory(Integer id);
}
