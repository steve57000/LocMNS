package edu.steve.java_spring.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "equipment_model")
@Getter
@Setter
public class EquipmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer equipmentModelId;

    @Column(nullable = false)
    private String reference;

    @Column(nullable = true)
    private String uri;

    @Column(columnDefinition = "TEXT")
    private String description;

}
