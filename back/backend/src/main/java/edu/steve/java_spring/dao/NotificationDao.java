package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationDao extends JpaRepository<Notification, Integer> {
    // Vous pouvez ajouter des méthodes de recherche personnalisées si nécessaire
}


