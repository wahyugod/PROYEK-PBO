# Sistem Manajemen Pegawai (Java CLI)

Program ini adalah aplikasi berbasis terminal untuk mengelola data pegawai dengan dua jenis pegawai: Manager dan Staff.

## Fitur Utama

1. Tambah Manager
   - Input: ID, nama, dan jumlah tunjangan.
   - Data disimpan sebagai objek Manager.

2. Tambah Staff
   - Input: ID, nama, dan jam lembur.
   - Validasi: jika jam lembur kurang dari 0, sistem otomatis mengubah menjadi 0.

3. Tampilkan Data Pegawai
   - Menampilkan seluruh data pegawai yang sudah dimasukkan.
   - Jika belum ada data, sistem menampilkan pesan bahwa data masih kosong.

4. Keluar Program
   - Menghentikan aplikasi secara aman.

## Konsep OOP yang Digunakan

- Enkapsulasi
  - Kelas Pegawai menyimpan atribut id dan nama sebagai private.
  - Akses data dilakukan melalui getter dan setter.

- Inheritance
  - Manager dan Staff mewarisi kelas Pegawai.

- Polimorfisme
  - Method tampilkanInfo() di kelas Pegawai dioverride oleh Manager dan Staff.
  - Saat menampilkan data dari list bertipe Pegawai, method yang terpanggil menyesuaikan tipe objek aslinya.

## Struktur File

- Main.java: menu utama, input pengguna, alur program.
- Pegawai.java: kelas induk (parent class).
- Manager.java: kelas turunan untuk data manager.
- Staff.java: kelas turunan untuk data staff.

## Cara Menjalankan

1. Kompilasi semua file Java:

   javac Main.java Pegawai.java Manager.java Staff.java

2. Jalankan program:

   java Main

## Contoh Alur Singkat

- Pilih menu 1 untuk menambah Manager.
- Pilih menu 2 untuk menambah Staff.
- Pilih menu 3 untuk melihat seluruh data pegawai.
- Pilih menu 4 untuk keluar.
