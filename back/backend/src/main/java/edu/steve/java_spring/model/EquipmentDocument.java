package edu.steve.java_spring.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "EquipmentDocument")
public class EquipmentDocument {

    @EmbeddedId
    private EquipmentDocumentId id;

    @ManyToOne
    @MapsId("documentId")
    @JoinColumn(name = "document_id")
    private Document document;

    @ManyToOne
    @MapsId("equipmentModelId")
    @JoinColumn(name = "equipment_model_id")
    private Equipment equipment;
}
