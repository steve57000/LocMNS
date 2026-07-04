package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Users;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersDao extends JpaRepository<Users, Integer> {
    @EntityGraph(attributePaths = {"userRoles", "userRoles.role"})
    Optional<Users> findByEmail(String email);
}
