package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.UserRole;
import edu.steve.java_spring.model.UserRoleId;
import edu.steve.java_spring.service.user_role.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user-roles")
public class UserRoleController {

    protected UserRoleService userRoleService;

    @Autowired
    public UserRoleController(UserRoleService userRoleService) {
        this.userRoleService = userRoleService;
    }

    // Récupérer toutes les associations utilisateur-role
    @GetMapping
    public ResponseEntity<List<UserRole>> getAllUserRoles() {
        List<UserRole> userRoles = userRoleService.findAllUserRoles();
        return ResponseEntity.ok(userRoles);
    }

    // Récupérer une association par son identifiant composite
    @GetMapping("/{userId}/{roleId}")
    public ResponseEntity<UserRole> getUserRoleById(@PathVariable Integer userId, @PathVariable Integer roleId) {
        UserRoleId id = new UserRoleId(userId, roleId);
        UserRole userRole = userRoleService.findUserRoleById(id);
        if (userRole == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userRole);
    }

    // Créer une nouvelle association utilisateur-role
    @PostMapping
    public ResponseEntity<UserRole> createUserRole(@RequestBody UserRole userRole) {
        UserRole createdUserRole = userRoleService.createUserRole(userRole);
        return ResponseEntity.ok(createdUserRole);
    }

    // Mettre à jour une association existante
    @PutMapping("/{userId}/{roleId}")
    public ResponseEntity<UserRole> updateUserRole(@PathVariable Integer userId, @PathVariable Integer roleId, @RequestBody UserRole userRole) {
        UserRoleId id = new UserRoleId(userId, roleId);
        UserRole updatedUserRole = userRoleService.updateUserRole(id, userRole);
        if (updatedUserRole == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedUserRole);
    }

    // Supprimer une association
    @DeleteMapping("/{userId}/{roleId}")
    public ResponseEntity<Void> deleteUserRole(@PathVariable Integer userId, @PathVariable Integer roleId) {
        UserRoleId id = new UserRoleId(userId, roleId);
        boolean deleted = userRoleService.deleteUserRole(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
