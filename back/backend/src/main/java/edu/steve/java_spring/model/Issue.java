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
@Table(name = "ISSUE")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    @Column(name = "report_date")
    @NotNull
    private LocalDateTime reportDate;

    @Column(name = "resolution_date")
    private LocalDateTime resolutionDate;

    @Column(columnDefinition = "TEXT")
    @NotBlank
    private String description;

    @Column(nullable = false)
    @NotBlank
    private String status;

    // Relation ManyToOne vers USER_ pour le reporter
    @ManyToOne(optional = false)
    @JoinColumn(name = "reported_by", nullable = false)
    private Users reportedBy;

    // Relation ManyToOne vers EQUIPMENT pour l'équipement concerné
    @ManyToOne(optional = false)
    @JoinColumn(name = "equipment_id", nullable = false)
    private Equipment equipment;
}
