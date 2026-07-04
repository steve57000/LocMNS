package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "LOCATION")
public class Location {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer locationId;

   @Column(nullable = false)
   @NotBlank
   private String site;

   @Column
   private String floors;

   @Column
   private String department;
}
