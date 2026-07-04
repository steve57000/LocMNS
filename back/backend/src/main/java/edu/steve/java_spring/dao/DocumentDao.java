package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentDao extends JpaRepository<Document, Integer> {
   // Ajoutez des méthodes personnalisées si nécessaire, par exemple :
   // List<Document> findByDocumentType(String documentType);
}
