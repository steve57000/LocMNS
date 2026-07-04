package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.EquipmentDocument;
import edu.steve.java_spring.model.EquipmentDocumentId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentDocumentDao extends JpaRepository<EquipmentDocument, EquipmentDocumentId> {}

