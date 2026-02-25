package mk.ukim.finki.vezilka.translation.controller;

import mk.ukim.finki.vezilka.translation.model.Document;
import mk.ukim.finki.vezilka.translation.model.DocumentVersion;
import mk.ukim.finki.vezilka.translation.repository.DocumentRepository;
import mk.ukim.finki.vezilka.translation.repository.DocumentVersionRepository;
import mk.ukim.finki.vezilka.translation.service.DocumentService;
import mk.ukim.finki.vezilka.translation.service.LlmService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Controller
public class DocumentController {

    private final DocumentService documentService;
    private final LlmService llmService;
    public DocumentController(LlmService llmService, DocumentService documentService) {
        this.documentService = documentService;
        this.llmService = llmService;
    }

    // ---------------- HOME ----------------

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("documents",
                documentService.getAllDocuments());
        return "home";
    }

    // ---------------- CREATE NEW DOCUMENT ----------------

    @PostMapping("/document/create")
    public String createDocument(@RequestParam String title) {
        Document doc = documentService.createDocument(title);
        return "redirect:/document/" + doc.getId();
    }

    // ---------------- OPEN EDITOR ----------------

    @GetMapping("/document/{id}")
    public String openEditor(@PathVariable Long id, Model model) {

        Document doc = documentService.getDocument(id);
        DocumentVersion latest =
                documentService.getLatestVersion(doc);

        model.addAttribute("document", doc);
        model.addAttribute("version", latest);

        return "editor";
    }

    // ---------------- TRANSLATE ----------------

    @PostMapping("/document/{id}/translate")
    public String translate(@PathVariable Long id,
                            @RequestParam String sourceText,
                            Model model) {

        Document doc = documentService.getDocument(id);

        String translated = llmService.translate(sourceText);

        model.addAttribute("document", doc);
        model.addAttribute("sourceText", sourceText);
        model.addAttribute("targetText", translated);

        return "editor";
    }

    // ---------------- SAVE VERSION ----------------

    @PostMapping("/document/{id}/save")
    public String save(@PathVariable Long id,
                       @RequestParam String sourceText,
                       @RequestParam String targetText) {

        Document doc = documentService.getDocument(id);

        documentService.saveNewVersion(doc, sourceText, targetText);

        return "redirect:/document/" + id;
    }

    // ---------------- FILE UPLOAD ----------------

    @PostMapping("/document/{id}/upload")
    public String upload(@PathVariable Long id,
                         @RequestParam MultipartFile file,
                         Model model) throws IOException {

        Document doc = documentService.getDocument(id);

        String content =
                new String(file.getBytes(), StandardCharsets.UTF_8);

        model.addAttribute("document", doc);
        model.addAttribute("sourceText", content);
        model.addAttribute("targetText", "");

        return "editor";
    }


    // ---------------- HISTORY ----------------

    @GetMapping("/document/{id}/history")
    public String history(@PathVariable Long id, Model model) {

        Document doc = documentService.getDocument(id);

        model.addAttribute("document", doc);
        model.addAttribute("versions",
                documentService.getVersions(doc));

        return "history";
    }

}
