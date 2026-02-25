package mk.ukim.finki.vezilka.translation.service;

import mk.ukim.finki.vezilka.translation.model.Document;
import mk.ukim.finki.vezilka.translation.model.DocumentVersion;
import mk.ukim.finki.vezilka.translation.repository.DocumentRepository;
import mk.ukim.finki.vezilka.translation.repository.DocumentVersionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentVersionRepository documentVersionRepository;
    public DocumentService(DocumentRepository documentRepository,
                           DocumentVersionRepository documentVersionRepository) {
        this.documentRepository = documentRepository;
        this.documentVersionRepository = documentVersionRepository;
    }

    public Document createDocument(String title) {
        Document doc = new Document();
        doc.setTitle(title);
        doc.setCreatedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }

    public Document getDocument(Long id) {
        return documentRepository.findById(id)
                .orElseThrow();
    }

    public DocumentVersion getLatestVersion(Document document) {
        return documentVersionRepository
                .findTopByDocumentOrderByVersionNumberDesc(document);
    }

    public void saveNewVersion(Document document,
                               String sourceText,
                               String targetText) {

        DocumentVersion latest =
                documentVersionRepository
                        .findTopByDocumentOrderByVersionNumberDesc(document);

        int newVersion = (latest == null)
                ? 1
                : latest.getVersionNumber() + 1;

        DocumentVersion version = new DocumentVersion();
        version.setDocument(document);
        version.setSourceText(sourceText);
        version.setTargetText(targetText);
        version.setVersionNumber(newVersion);
        version.setCreatedAt(LocalDateTime.now());

        documentVersionRepository.save(version);
    }

    public List<DocumentVersion> getVersions(Document document) {
        return documentVersionRepository
                .findByDocumentOrderByVersionNumberDesc(document);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

}
