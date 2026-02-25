package mk.ukim.finki.vezilka.translation.repository;

import mk.ukim.finki.vezilka.translation.model.Document;
import mk.ukim.finki.vezilka.translation.model.DocumentVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Long> {

    DocumentVersion findTopByDocumentOrderByVersionNumberDesc(Document document);

    List<DocumentVersion> findByDocumentOrderByVersionNumberDesc(Document document);
}
