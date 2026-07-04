package edu.steve.java_spring.service.equipment_category;

import edu.steve.java_spring.dao.EquipmentCategoryDao;
import edu.steve.java_spring.model.EquipmentCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentCategoryServiceImpl implements EquipmentCategoryService {

    protected EquipmentCategoryDao categoryDao;

    @Autowired
    public EquipmentCategoryServiceImpl(EquipmentCategoryDao categoryDao) {
        this.categoryDao = categoryDao;
    }

    @Override
    public List<EquipmentCategory> findAllCategories() {
        return categoryDao.findAll();
    }

    @Override
    public EquipmentCategory findCategoryById(Integer id) {
        Optional<EquipmentCategory> category = categoryDao.findById(id);
        return category.orElse(null);
    }

    @Override
    public EquipmentCategory createCategory(EquipmentCategory category) {
        return categoryDao.save(category);
    }

    @Override
    public EquipmentCategory updateCategory(Integer id, EquipmentCategory category) {
        EquipmentCategory existingCategory = findCategoryById(id);
        if (existingCategory != null) {
            existingCategory.setName(category.getName());
            existingCategory.setDescription(category.getDescription());
            existingCategory.setUri(category.getUri());
            return categoryDao.save(existingCategory);
        }
        return null;
    }

    @Override
    public boolean deleteCategory(Integer id) {
        if (categoryDao.existsById(id)) {
            categoryDao.deleteById(id);
            return true;
        }
        return false;
    }
}
