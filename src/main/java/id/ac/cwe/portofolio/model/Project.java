package id.ac.cwe.portofolio.model;

import jakarta.validation.constraints.NotBlank;

/** Proyek. Field id diisi server, bukan dari body request. */
public record Project(
        Long id,
        @NotBlank(message = "judul wajib diisi") String judul,
        @NotBlank(message = "deskripsi wajib diisi") String deskripsi,
        @NotBlank(message = "teknologi wajib diisi") String teknologi) {

    public Project withId(Long newId) {
        return new Project(newId, judul, deskripsi, teknologi);
    }
}
