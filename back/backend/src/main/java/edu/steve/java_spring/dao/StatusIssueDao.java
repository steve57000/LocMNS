package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.StatusIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusIssueDao extends JpaRepository<StatusIssue, Integer> {
   // Ajoutez des méthodes personnalisées si nécessaire
}

