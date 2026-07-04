package edu.steve.java_spring.service.document;

import edu.steve.java_spring.dao.DocumentDao;
import edu.steve.java_spring.model.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentServiceImpl implements DocumentService {

    @Autowired
    public DocumentServiceImpl(DocumentDao documentDao) {
        this.documentDao = documentDao;
    }

    protected DocumentDao documentDao;

    @Override
    public List<Document> findAllDocuments() {
        return documentDao.findAll();
    }

    @Override
    public Document findDocumentById(Integer id) {
        Optional<Document> document = documentDao.findById(id);
        return document.orElse(null);
    }

    @Override
    public Document createDocument(Document document) {
        return documentDao.save(document);
    }

    @Override
    public Document updateDocument(Integer id, Document document) {
        Document existingDocument = findDocumentById(id);
        if (existingDocument != null) {
            existingDocument.setTitle(document.getTitle());
            existingDocument.setDocumentType(document.getDocumentType());
            existingDocument.setPath(document.getPath());
            return documentDao.save(existingDocument);
        }
        return null;
    }

    @Override
    public boolean deleteDocument(Integer id) {
        if (documentDao.existsById(id)) {
            documentDao.deleteById(id);
            return true;
        }
        return false;
    }
}

