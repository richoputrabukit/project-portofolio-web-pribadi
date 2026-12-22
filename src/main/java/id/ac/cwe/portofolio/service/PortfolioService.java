package id.ac.cwe.portofolio.service;

import id.ac.cwe.portofolio.model.ContactMessage;
import id.ac.cwe.portofolio.model.Education;
import id.ac.cwe.portofolio.model.Profile;
import id.ac.cwe.portofolio.model.Project;
import id.ac.cwe.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Mengelola semua data portofolio di memori (List).
 * GANTI data contoh di bawah ini dengan data diri Anda.
 */
@Service
public class PortfolioService {

    private final Profile profile = new Profile(
            "Richo Dwi Putra Bukit",
            "202515049",
            "Teknologi Rekayasa Perangkat Lunak",
            "Politeknik Kelapa Sawit Citra Widya Edukasi",
            "Mahasiswa & Web Developer",
            "/img/foto.jpg",
            "Saya mahasiswa yang antusias membangun aplikasi web yang rapi, cepat, "
                    + "dan mudah digunakan dengan Java dan Spring Boot.",
            3,
            "richo@mhs.cwe.ac.id",
            "https://github.com/richoputrabukit",
            "085262399530");

    private final List<Education> educations = List.of(
            new Education("D4", "Politeknik Kelapa Sawit Citra Widya Edukasi",
                    "Teknologi Rekayasa Perangkat Lunak", "2025 - sekarang"),
            new Education("SMA", "SMA Negeri 1 Deli Tua", "Umum", "2022 - 2025"),
            new Education("SMP", "SMP Negeri 1 Deli Tua", "Umum", "2019 - 2022"));

    private final List<Skill> skills = List.of(
            new Skill("Java", 85, "JV"),
            new Skill("Spring Boot", 80, "SB"),
            new Skill("HTML", 90, "H5"),
            new Skill("CSS", 85, "C3"),
            new Skill("JavaScript", 75, "JS"),
            new Skill("MySQL", 70, "SQL"),
            new Skill("Git", 80, "GT"),
            new Skill("Bootstrap", 80, "BS"),
            new Skill("REST API", 75, "API"));

    private final List<Project> projects = new CopyOnWriteArrayList<>();
    private final List<ContactMessage> messages = new CopyOnWriteArrayList<>();
    private final AtomicLong projectSeq = new AtomicLong();
    private final AtomicLong messageSeq = new AtomicLong();

    public PortfolioService() {
        projects.add(new Project(projectSeq.incrementAndGet(), "Sistem Absensi Mahasiswa",
                "Aplikasi absensi berbasis web dengan rekap kehadiran per mata kuliah.",
                "Spring Boot, Thymeleaf, MySQL"));
        projects.add(new Project(projectSeq.incrementAndGet(), "Website Sistem Pemira",
                "Aplikasi web Pemilihan Raya (Pemira) untuk pemungutan suara dan rekapitulasi hasil secara online.",
                "HTML, CSS, JavaScript, GitHub"));
        projects.add(new Project(projectSeq.incrementAndGet(), "Dashboard Penjualan",
                "Dashboard ringkasan penjualan harian dan bulanan dalam bentuk grafik.",
                "HTML, CSS, JavaScript, REST API"));
    }

    // ---- Profil, pendidikan, keahlian ----
    public Profile getProfile() { return profile; }
    public List<Education> getEducations() { return educations; }
    public List<Skill> getSkills() { return skills; }

    // ---- Proyek ----
    public List<Project> getProjects() { return List.copyOf(projects); }

    public Optional<Project> getProject(Long id) {
        return projects.stream().filter(p -> p.id().equals(id)).findFirst();
    }

    public Project addProject(Project input) {
        Project saved = input.withId(projectSeq.incrementAndGet());
        projects.add(saved);
        return saved;
    }

    public Optional<Project> updateProject(Long id, Project input) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).id().equals(id)) {
                Project updated = input.withId(id);
                projects.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.id().equals(id));
    }

    // ---- Pesan kontak ----
    public ContactMessage addMessage(ContactMessage input) {
        ContactMessage saved = input.withId(messageSeq.incrementAndGet());
        messages.add(saved);
        return saved;
    }
}
