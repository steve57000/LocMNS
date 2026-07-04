package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "EquipmentHistory")
public class EquipmentHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer historyId;

    @Column(name = "modification_date", nullable = false)
    @NotNull
    private LocalDateTime modificationDate;

    @Column(columnDefinition = "TEXT", nullable = false)
    @NotBlank
    private String description;

    // Relation ManyToOne vers EQUIPMENT
    @ManyToOne(optional = false)
    @JoinColumn(name = "equipment_id", nullable = false)
    @NotNull
    private Equipment equipment;
}
