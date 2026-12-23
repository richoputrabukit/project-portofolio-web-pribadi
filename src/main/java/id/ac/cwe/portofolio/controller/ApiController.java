package id.ac.cwe.portofolio.controller;

import id.ac.cwe.portofolio.model.ContactMessage;
import id.ac.cwe.portofolio.model.Education;
import id.ac.cwe.portofolio.model.Profile;
import id.ac.cwe.portofolio.model.Project;
import id.ac.cwe.portofolio.model.Skill;
import id.ac.cwe.portofolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/** Endpoint REST yang mengembalikan JSON. */
@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService service;

    public ApiController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public Profile profile() {
        return service.getProfile();
    }

    @GetMapping("/education")
    public List<Education> education() {
        return service.getEducations();
    }

    @GetMapping("/skills")
    public List<Skill> skills() {
        return service.getSkills();
    }

    @GetMapping("/projects")
    public List<Project> projects() {
        return service.getProjects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> project(@PathVariable Long id) {
        return service.getProject(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> create(@Valid @RequestBody Project project) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addProject(project));
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Project project) {
        return service.updateProject(id, project)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return service.deleteProject(id)
                ? ResponseEntity.noContent().build()
                : notFound(id);
    }

    @GetMapping("/contact")
    public List<ContactMessage> contacts() {
        return service.getMessages();
    }

    @PostMapping("/contact")
    public ResponseEntity<Map<String, Object>> contact(@Valid @RequestBody ContactMessage message) {
        ContactMessage saved = service.addMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("status", "Pesan berhasil dikirim", "id", saved.id()));
    }

    private ResponseEntity<Map<String, Object>> notFound(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("status", 404, "error", "Not Found",
                        "message", "Proyek dengan id " + id + " tidak ditemukan"));
    }
}
