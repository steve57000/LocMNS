package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "LOAN")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer loanId;

    @Column(name = "request_date")
    private LocalDateTime requestDate;

    @Column(name = "approval_date")
    private LocalDateTime approvalDate;

    @Column(name = "loan_date")
    private LocalDateTime loanDate;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "return_date")
    private LocalDateTime returnDate;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(name = "return_condition", length = 255)
    private String returnCondition;

    // Manager qui valide l'emprunt
    @ManyToOne(optional = false)
    @JoinColumn(name = "manager_id", nullable = false)
    @NotNull
    private Users manager;

    // Emprunteur
    @ManyToOne(optional = false)
    @JoinColumn(name = "borrower_id", nullable = false)
    @NotNull
    private Users borrower;

    // Équipement emprunté
    @ManyToOne(optional = false)
    @JoinColumn(name = "equipment_id", nullable = false)
    @NotNull
    private Equipment equipment;
}
