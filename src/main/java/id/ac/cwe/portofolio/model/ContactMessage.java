package id.ac.cwe.portofolio.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Pesan dari formulir kontak. */
public record ContactMessage(
        Long id,
        @NotBlank(message = "nama wajib diisi") String nama,
        @NotBlank(message = "email wajib diisi")
        @Email(message = "format email tidak valid") String email,
        @NotBlank(message = "pesan wajib diisi") String pesan) {

    public ContactMessage withId(Long newId) {
        return new ContactMessage(newId, nama, email, pesan);
    }
}
