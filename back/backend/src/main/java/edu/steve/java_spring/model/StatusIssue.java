package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "status_issue")
public class StatusIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer statusIssueId;

    @Column(nullable = false)
    @NotBlank
    private String status;
}
