package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "RESERVATION")
public class Reservation {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer reservationId;

   @Column(name = "reservation_date")
   @NotNull
   private LocalDateTime reservationDate;

   @Column(name = "start_date")
   @NotNull
   private LocalDateTime startDate;

   @Column(name = "end_date")
   @NotNull
   private LocalDateTime endDate;

   @Column(length = 255)
   @NotNull
   private String status;

   // Relation ManyToOne vers USER_
   @ManyToOne(optional = false)
   @JoinColumn(name = "user_id", nullable = false)
   @NotNull
   private Users user;

   // Relation ManyToOne vers EQUIPMENT
   @ManyToOne(optional = false)
   @JoinColumn(name = "equipment_id", nullable = false)
   @NotNull
   private Equipment equipment;
}
