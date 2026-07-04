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
@Table(name = "NOTIFICATION")
public class Notification {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer notificationId;

   @Column(name = "notification_date")
   private LocalDateTime notificationDate;

   @NotBlank
   @Column(columnDefinition = "TEXT")
   private String message;

   @NotBlank
   @Column(length = 255)
   private String status;

   @NotBlank
   @Column(length = 255)
   private String type;

   // Association vers l'utilisateur (l'utilisateur qui reçoit la notification)
   @ManyToOne
   @JoinColumn(name = "user_id", nullable = false)
   @NotNull
   private Users user;
}
