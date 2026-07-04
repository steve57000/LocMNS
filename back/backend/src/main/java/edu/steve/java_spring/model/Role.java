package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roleId;

    @Column(name = "role_name", nullable = false)
    @NotBlank
    private String roleName;

    @Column(columnDefinition = "TEXT")
    private String roleDescription;

    @Column(nullable = false)
    private Integer level;

}
