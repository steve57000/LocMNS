package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.EquipmentCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentCategoryDao extends JpaRepository<EquipmentCategory, Integer> {
   // Vous pouvez ajouter des méthodes de recherche personnalisées si nécessaire
}
