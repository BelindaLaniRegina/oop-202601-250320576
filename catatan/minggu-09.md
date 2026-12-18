# Catatan Minggu 9: Exception Handling

## Yang saya kerjakan
Pada minggu ini saya ada mengerjakan beberapa hal yang berkaitan dengan Exception Handling. Di bagian exception saya memperbaiki konstruktor tiga kelas, yaitu PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException supaya pesan error-nya lebih jelas. Terus di Peminjaman.java saya menambahkan method ubahStatus(), sedangkan di JadwalPeminjaman.java saya menambahkan method ajukan() untuk mengecek bentrok jadwal dan kuota laptop sebelum pengajuan ditambahkan. Saya juga membuat tes sendiri dan menambahkan asumsi A-07 di docs/asumsi.md.

## Keputusan desain
Di minggu ini saya ada mengerjakan beberapa hal yang berkaitan dengan Exception Handling. Di bagian exception saya memperbaiki konstruktor tiga kelas, yaitu PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException supaya pesan error-nya lebih jelas. Terus di Peminjaman.java saya menambahkan method ubahStatus(), sedangkan di JadwalPeminjaman.java saya menambahkan method ajukan() untuk mengecek bentrok jadwal dan kuota laptop sebelum pengajuan ditambahkan. Saya juga membuat tes sendiri dan menambahkan asumsi A-07 di docs/asumsi.md.

## Kendala
Nah, kendala yang saya alami minggu ini yaitu masih bingung menentukan status mana saja yang dianggap menempati jadwal dan mana yang tidak. Selain itu, saya juga sempat kesulitan membuat pesan exception yang harus memuat informasi tertentu, seperti kode aset dan angka kuota. Tapi setelah diperiksa dan diperbaiki, pengujian bisa berjalan sesuai ketentuan.

## Penggunaan AI
- Alat yang dipakai: Kiro CLI (Claude)
- Bagian yang dibantu AI: Jumjur hampir semuanya di bantu dalam pengerjaan ini
- Prompt utama: Seperti biasa saya akan menyuruh ai menjelaskan apa saja yang diperlu di perhatikan dalam pengerjaan minggu 9 ini.
- Yang saya ubah atau tolak dari saran AI: Pada minggu ini kebetulan tidak ada yang saya tolak maupun ubah saran yang ai beriikan untuk saya, karena menurut saya jawaban dia sangat membantu dan masih masuk akal.
- Satu hal yang saya pahami lebih baik sekarang: Saya jadi lebih memahami penggunaan exception untuk menangani kesalahan sekaligus menjaga kondisi objek supaya tidak berubah ketika terjadi kegagalan.


