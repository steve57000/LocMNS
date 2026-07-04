package edu.steve.java_spring.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "equipment")
@Getter
@Setter
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer equipmentId;

    @Column(nullable = false)
    private String name;

    @Column(name = "warranty_expiry")
    @NotBlank
    private LocalDate warrantyExpiry;

    @Column(name = "purchase_date")
    @NotBlank
    private LocalDate purchaseDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "equipment_model_id", nullable = false)
    @JsonIgnoreProperties({"description", "uri"})
    private EquipmentModel equipmentModel;

    @ManyToOne(optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    @JsonIgnoreProperties({"department", "floors"})
    private Location location;

    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    @JsonIgnoreProperties({"description", "uri"})
    private EquipmentCategory category;

    @ManyToOne(optional = false)
    @JoinColumn(name = "status_issue_id", nullable = false)
    @JsonIgnoreProperties({"status"})
    private StatusIssue statusIssue;

}

