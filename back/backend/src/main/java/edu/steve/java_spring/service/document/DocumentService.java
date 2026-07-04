package edu.steve.java_spring.service.document;

import edu.steve.java_spring.model.Document;
import java.util.List;

public interface DocumentService {
    List<Document> findAllDocuments();
    Document findDocumentById(Integer id);
    Document createDocument(Document document);
    Document updateDocument(Integer id, Document document);
    boolean deleteDocument(Integer id);
}

