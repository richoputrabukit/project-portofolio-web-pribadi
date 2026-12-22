# Portofolio Web - Spring Boot

Portofolio pribadi berbasis Spring Boot + Thymeleaf dengan endpoint REST (JSON).
Data disimpan di memori (List), jadi kembali ke data awal setiap aplikasi di-restart.

## Persyaratan
- Java 17+ (disarankan Java 21)
- Maven 3.9+ (atau pakai Maven bawaan IDE)
- HTTPie (https://httpie.io) untuk pengujian

## Cara menjalankan
```bash
mvn spring-boot:run
```
Buka http://localhost:8080 (port 8080).

## Mengganti data diri
Edit `src/main/java/id/ac/cwe/portofolio/service/PortfolioService.java`
(nama, NIM, program studi, email, GitHub, pendidikan, keahlian, proyek).
Taruh foto di `src/main/resources/static/img/foto.jpg` lalu ubah nilai `foto` menjadi `/img/foto.jpg`.

## Struktur proyek
```
src/main/java/id/ac/cwe/portofolio/
  PortofolioApplication.java
  controller/  PageController (HTML), ApiController (JSON), ApiExceptionHandler (400)
  model/       Profile, Education, Skill, Project, ContactMessage
  service/     PortfolioService
src/main/resources/
  templates/index.html
  static/css/style.css, static/js/main.js, static/img/
```

## Endpoint
| Metode | Endpoint | Fungsi | Status |
|---|---|---|---|
| GET | / | Halaman HTML portofolio | 200 |
| GET | /api/profile | Data profil | 200 |
| GET | /api/skills | Daftar keahlian | 200 |
| GET | /api/projects | Daftar proyek | 200 |
| GET | /api/projects/{id} | Detail proyek | 200 / 404 |
| POST | /api/projects | Tambah proyek | 201 / 400 |
| PUT | /api/projects/{id} | Ubah proyek | 200 / 404 |
| DELETE | /api/projects/{id} | Hapus proyek | 204 / 404 |
| POST | /api/contact | Kirim pesan kontak | 201 / 400 |

Tambahan: `GET /api/education`.

## Pengujian HTTPie
```bash
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1
http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"
# kasus gagal
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```

## Sumber & penggunaan AI
Kode dibuat dengan bantuan Claude (Anthropic), lalu dipelajari dan disesuaikan oleh penulis.
Tata letak mengacu pada gambar referensi desain dari dosen/penulis. Font: Inter & JetBrains Mono (Google Fonts).
