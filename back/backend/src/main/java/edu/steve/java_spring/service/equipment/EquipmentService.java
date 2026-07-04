package edu.steve.java_spring.service.equipment;

import edu.steve.java_spring.model.Equipment;

import java.time.LocalDateTime;
import java.util.List;

public interface EquipmentService {
    List<Equipment> findAll();
    Equipment findById(Integer id);
    Equipment create(Equipment equipment);
    Equipment update(Integer id, Equipment equipment);
    boolean delete(Integer id);

    List<Equipment> findAvailableOn(LocalDateTime date);
}
