package edu.steve.java_spring.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Setter
@Getter
public class EquipmentDocumentId implements Serializable {

    // Getters & setters
    private Integer documentId;
    private Integer equipmentModelId;

    public EquipmentDocumentId() {}

    public EquipmentDocumentId(Integer documentId, Integer equipmentModelId) {
        this.documentId = documentId;
        this.equipmentModelId = equipmentModelId;
    }

    // equals & hashCode obligatoires pour une clé composite
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EquipmentDocumentId that)) return false;
        return Objects.equals(documentId, that.documentId) &&
                Objects.equals(equipmentModelId, that.equipmentModelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documentId, equipmentModelId);
    }
}
