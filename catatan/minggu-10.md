# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Di minggu ini saya ada mengerjakan beberapa hal yang berkaitan dengan Design Pattern dan Testing. Di bagian AsetFactory.java saya menambahkan method buat() untuk membuat tiga jenis aset, yaitu Ruang, Laptop, dan AlatLab, sekaligus menambahkan validasi pada atribut yang dimasukkan. Terus di LayananDenda.java saya memastikan penerapan Strategy sudah berjalan dengan benar dan strategi null tetap ditolak. Selain itu, saya juga membuat sepuluh tes buatan sendiri yang mencakup Factory, Strategy, denda progresif, dan bentrok batas waktu.

## Keputusan desain
Factory saya buat sebagai satu-satunya tempat memvalidasi masukan teks sebelum sampai ke konstruktor model, karena lebih mudah menjaga satu gerbang daripada menabur validasi ke mana-mana. Nama tingkat risiko saya baca tanpa peduli besar kecil huruf supaya "tinggi" dan "TINGGI" sama-sama diterima, tapi nama yang memang tidak dikenal tetap ditolak. Untuk tes, saya pilih yang menutup jalur gagal factory, pergantian strategi denda tanpa mengubah kelas, sifat denda progresif, dan bentrok batas waktu, karena semuanya menjaga keputusan di docs/asumsi.md supaya tidak berubah diam-diam.

## Kendala
Nah, kendala yang saya alami minggu ini yaitu masih cukup kesulitan menentukan berbagai kemungkinan input yang salah untuk dijadikan bahan pengujian. Contohnya seperti kapasitas berupa teks, kapasitas nol, dan tingkat risiko yang tidak dikenal. Selain itu, saya juga sempat mengalami error karena ada kelas yang belum di-import. Tapi setelah diperbaiki, semua pengujian bisa dijalankan dengan baik.

## Penggunaan AI
- Alat yang dipakai: Kiro CLI (Claude)
- Bagian yang dibantu AI: Jumjur hampir semuanya di bantu dalam pengerjaan ini
- Prompt utama: Seperti biasa saya akan menyuruh ai menjelaskan apa saja yang diperlu di perhatikan dalam pengerjaan minggu 10 ini.
- Yang saya ubah atau tolak dari saran AI: Pada minggu ini alhamdulillah tidak ada yang saya tolak maupun ubah saran yang ai beriikan untuk saya, karena menurut saya jawaban dia sangat membantu dan masih masuk akal.
- Satu hal yang saya pahami lebih baik sekarang: Strategy terasa nyata bukan saat interface-nya dibuat, tetapi saat satu tes membuktikan hasil berubah hanya karena objek strategi yang disuntikkan berbeda, tanpa satu baris pun di kelas layanannya berubah.

