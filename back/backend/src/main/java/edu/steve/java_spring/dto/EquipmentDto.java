package edu.steve.java_spring.dto;

import lombok.Data;
import java.time.LocalDate;
import edu.steve.java_spring.model.Equipment;

@Data
public class EquipmentDto {
    private Integer equipmentId;
    private String name;
    private LocalDate purchaseDate;
    private LocalDate warrantyExpiry;
    private String modelReference;
    private String locationSite;
    private String categoryName;
    private Integer statusIssueId;

    public static EquipmentDto fromEntity(Equipment e) {
        EquipmentDto dto = new EquipmentDto();
        dto.setEquipmentId(e.getEquipmentId());
        dto.setName(e.getName());
        dto.setPurchaseDate(e.getPurchaseDate());
        dto.setWarrantyExpiry(e.getWarrantyExpiry());
        dto.setModelReference(e.getEquipmentModel().getReference());
        dto.setLocationSite(e.getLocation().getSite());
        dto.setCategoryName(e.getCategory().getName());
        dto.setStatusIssueId(e.getStatusIssue().getStatusIssueId());
        return dto;
    }
}
