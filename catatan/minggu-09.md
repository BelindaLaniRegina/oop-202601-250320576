# Catatan Minggu 9: Exception Handling

## Yang saya kerjakan
Minggu ini saya mengerjakan tiga exception domain dan dua method baru. Konstruktor `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException` saya ubah supaya pesannya informatif: yang bentrok menyebut kode aset, yang kuotanya habis menyebut id peminjam dan angka kuota, dan yang statusnya tidak sah menyebut status asal serta tujuannya. Di `Peminjaman` saya isi `ubahStatus` yang hanya menerima perpindahan sesuai docs/aturan-bisnis.md, dan di `JadwalPeminjaman` saya isi `ajukan` yang memeriksa bentrok dulu, lalu kuota laptop, baru menambahkan pengajuan ke daftar. Saya juga menambah tes sendiri di `mahasiswa/KuotaDanStatusTest.java` dan mencatat keputusan ambigu di docs/asumsi.md A-07.

## Keputusan desain
DIAJUKAN tidak saya hitung dalam kuota laptop karena barangnya belum pasti dipegang peminjam, jadi tidak adil kalau slot kuota terkunci begitu saja. Kuota hanya menghitung laptop berstatus DISETUJUI atau DIPINJAM milik peminjam yang sama, sesuai aturan pasti di docs/aturan-bisnis.md. Untuk jadwal, peminjaman berstatus DITOLAK, DIBATALKAN, atau DIKEMBALIKAN saya anggap sudah tidak menempati slot asetnya, sehingga peminjam lain boleh mengajukan pada rentang waktu yang sama. `ajukan` sengaja saya susun urutannya cek bentrok dulu baru kuota, dan begitu ada yang gagal tidak ada satu baris pun ditambahkan ke daftar supaya keadaan objek tetap konsisten.

## Kendala
Yang paling ribet adalah membuat pesan exception yang benar-benar memuat informasi yang diminta tes, misalnya angka kuota harus muncul sebagai teks di pesan KuotaHabisException. Selain itu saya sempat bingung status mana yang masih mengikat jadwal, karena kalau DIKEMBALIKAN tetap dihitung bentrok, aset yang sama tidak akan pernah bisa dipinjam lagi di rentang waktu lampau. Akhirnya saya pisahkan logika itu jadi method kecil `masihMenempatiJadwal` dan `laptopAktifMilik` supaya `ajukan` mudah dibaca.

## Penggunaan AI
- Alat yang dipakai: Kiro CLI (Claude)
- Bagian yang dibantu AI: konstruktor tiga exception, Peminjaman.ubahStatus, JadwalPeminjaman.ajukan beserta helper masihMenempatiJadwal dan laptopAktifMilik, tes mahasiswa/KuotaDanStatusTest, entri A-07 di docs/asumsi.md, dan catatan ini.
- Prompt utama: (1) "Kerjakan minggu-09 sesuaikan pengerjaan pada file docs/minggu-09.md untuk hasil pengerjaan pada file catatan/minggu-09.md" (2) saya minta AI memeriksa pesan exception terhadap aturan pasti minggu 9 dan menjalankan scripts/uji.ps1 sampai hijau.
- Yang saya ubah atau tolak dari saran AI: saat pengeditan ada baris percobaan yang tidak perlu di ajukan (pemanggilan helper dummy `naru`), saya minta itu dibersihkan supaya kodenya bersih. Keputusan bahwa DIAJUKAN tidak masuk kuota dan status akhir tidak menempati jadwal tetap saya yang ambil, bukan AI, lalu saya turunkan ke kode dan tes.
- Satu hal yang saya pahami lebih baik sekarang: exception domain yang dipakai sebagai kontrak, dipakai untuk menjaga objek tetap konsisten, karena validasi dilakukan sebelum keadaan diubah sehingga kegagalan tidak meninggalkan data setengah jadi.


