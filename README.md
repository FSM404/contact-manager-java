# 📱 Java Contact Manager (JDBC + DAO Pattern)

Aplikasi pengelola kontak berbasis terminal yang dibangun menggunakan Java. Proyek ini mendemonstrasikan implementasi operasi CRUD lengkap dengan database MySQL dan arsitektur kode yang bersih.

## 🚀 Fitur Utama
- **CRUD Lengkap**: Tambah, Lihat, Update, dan Hapus kontak.
- **Pencarian Pintar**: Menggunakan **Java Stream API** untuk mencari kontak secara efisien.
- **Arsitektur DAO**: Pemisahan logika bisnis dan akses database agar kode mudah dikelola.
- **UI Terminal Berwarna**: Menggunakan kode ANSI untuk pengalaman pengguna yang lebih baik.

## 🛠️ Teknologi yang Digunakan
- **Bahasa**: Java 17+
- **Database**: MySQL / MariaDB
- **Build Tool**: Maven
- **Driver**: MySQL Connector/J
- **Version Control**: Git & GitHub

## 📂 Struktur Proyek
- `Main.java`: Menangani antarmuka pengguna (CLI) dan input.
- `ContactDAO.java`: Menangani seluruh logika database (SQL).
- `Contact.java`: Model data objek kontak.
- `DatabaseConfig.java`: Konfigurasi koneksi JDBC.
- `ConsoleColor.java`: Utilitas untuk pewarnaan teks terminal.

## 🔧 Cara Menjalankan
1. Pastikan database MySQL aktif dan buat database bernama `db_kontak`.
2. Jalankan perintah SQL berikut:
   ```sql
   CREATE TABLE contacts (
       id INT AUTO_INCREMENT PRIMARY KEY,
       nama VARCHAR(100) NOT NULL,
       nomor VARCHAR(20) NOT NULL
   );
3. Update kredensial database di DatabaseConfig.java.
4. Jalankan aplikasi menggunakan Maven:

mvn clean compile exec:java -Dexec.mainClass="com.example.Main"
