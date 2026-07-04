package edu.steve.java_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Users {

    public interface OnUpdate {}
    public interface OnCreate {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Integer userId;

    @Column(nullable = false)
    @NotBlank(groups = {OnUpdate.class, OnCreate.class})
    @ToString.Include
    private String firstName;

    @Column(nullable = false)
    @NotBlank(groups = {OnUpdate.class, OnCreate.class})
    @ToString.Include
    private String lastName;

    @Column(nullable = false, unique = true)
    @NotBlank(groups = {OnUpdate.class, OnCreate.class})
    @Email(groups = {OnUpdate.class, OnCreate.class})
    @ToString.Include
    private String email;

    @Column(nullable = false, updatable = false)
    @NotBlank(groups = {OnCreate.class})
    private String password;

    @Column
    private String address;

    @Column
    private String phone;

    @Column
    private String uri;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @EqualsAndHashCode.Exclude
    private Set<UserRole> userRoles = new HashSet<>();

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // Méthode de commodité pour récupérer la collection de Role
    public Set<Role> getRoles() {
        Set<Role> roles = new HashSet<>();
        for (UserRole ur : userRoles) {
            roles.add(ur.getRole());
        }
        return roles;
    }
}
