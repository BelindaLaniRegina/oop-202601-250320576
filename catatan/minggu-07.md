# Catatan Minggu 7: Koleksi

## Yang saya kerjakan
Minggu ini saya melengkapi empat method di class `JadwalPeminjaman`, yaitu `bentrok`, `semuaUrutMulai`, `perAset`, dan `hapus`. Fungsinya buat ngecek bentrok peminjaman, ngurutin data berdasarkan waktu mulai, ngelompokkin peminjaman berdasarkan aset, dan menghapus data berdasarkan ID. Saya juga bikin tes di `mahasiswa/BatasBentrokTest.java` buat ngecek berbagai kondisi bentrok. 

## Keputusan desain
Saya memutuskan kalau dua peminjaman yang waktunya cuma bersentuhan, misalnya satu selesai jam 11 dan yang lain mulai jam 11, itu nggak dihitung bentrok. Untuk penyimpanan data, saya tetap pakai satu `ArrayList` karena sudah cukup buat kebutuhan sekarang. Selain itu, hasil dari `semuaUrutMulai` dibuat sebagai salinan supaya data aslinya nggak ikut berubah kalau hasilnya dimodifikasi.

## Kendala
Bagian yang paling bikin mikir adalah menentukan kondisi bentrok, terutama kalau waktu selesai dan waktu mulai sama. Saya harus memastikan perhitungannya sesuai dengan keputusan bahwa waktu yang cuma bersentuhan bukan termasuk bentrok.

## Penggunaan AI
- Alat: Claude (Kiro CLI)
- Bantuan AI: Implementasi empat method di `JadwalPeminjaman`.
- Prompt: Seperti biasa saya akan menanyakan apa saya yang diperlukan dan dikerjakan untuk megerjakan minggu ini, lalu saya juga ada menannyakan error.
- Perubahan dari saran AI: Nggak ada yang saya tolak karena menurut saya dia sudah memberikan output yang masuk akal dan baik.
- Hal yang dipelajari: Saya jadi lebih paham penggunaan `List` dan `Map`, pentingnya mengembalikan salinan data, serta penggunaan `Comparator.comparing()` untuk sorting.