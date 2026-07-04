package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.EquipmentIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentIssueDao extends JpaRepository<EquipmentIssue, Integer> {
   // Méthodes personnalisées si nécessaire
}
