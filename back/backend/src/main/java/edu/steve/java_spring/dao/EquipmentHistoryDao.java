package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.EquipmentHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentHistoryDao extends JpaRepository<EquipmentHistory, Integer> {

}

