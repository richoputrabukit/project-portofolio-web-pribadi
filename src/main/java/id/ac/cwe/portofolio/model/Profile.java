package id.ac.cwe.portofolio.model;

/** Data profil pemilik portofolio. */
public record Profile(
        String nama,
        String nim,
        String programStudi,
        String kampus,
        String peran,
        String foto,
        String deskripsi,
        int semester,
        String email,
        String github,
        String telepon) {
}
