package mk.ukim.finki.vezilka.translation.repository;

import mk.ukim.finki.vezilka.translation.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
}
