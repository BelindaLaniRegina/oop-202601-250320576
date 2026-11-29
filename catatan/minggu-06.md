# Catatan Minggu 6 : UML dan SOLID

## Yang saya kerjakan
Di minggu keenam ini lumayan banyak yang saya kerjakan. Saya mulai dengan bikin Class Diagram menggunakan Mermaid yang isinya semua class dari minggu-minggu sebelumnya. Terus saya juga bikin Sequence Diagram untuk alur pengajuan peminjaman, mulai dari peminjaman yang berhasil, jadwal yang bentrok, sampai kuota laptop yang habis. Selain itu, saya juga bikin file `solid.md` yang membahas dua prinsip SOLID, yaitu OCP dan DIP. Saya juga sekalian ngisi kode `LayananDenda` yang sebelumnya masih `TODO` supaya bisa menggunakan interface `AturanDenda` lewat constructor.

## Keputusan desain
Untuk keputusan desain kali ini saya memilih OCP dan DIP karena menurut saya kedua prinsip ini paling kelihatan penerapannya di kode yang sudah dibuat. OCP saya tunjukkan lewat interface `AturanDenda` yang punya implementasi `DendaFlat` dan `DendaProgresif`. Jadi, kalau nantinya mau nambah aturan denda baru, nggak perlu mengubah kode yang sudah ada. Sedangkan DIP saya terapkan di `LayananDenda` yang menggunakan interface `AturanDenda` supaya tidak bergantung langsung sama class tertentu.

## Kendala
Kendala yang saya alami di minggu keenam ini yaitu masih agak bingung waktu bikin Class Diagram di Mermaid. Soalnya ada beberapa fitur UML yang ternyata belum sepenuhnya didukung. Saya juga sempat bingung menentukan hubungan antara `LayananDenda` dan `AturanDenda`, karena keduanya bukan hubungan inheritance. Akhirnya saya menggunakan relasi `o--` dengan label "uses (Strategy)" supaya lebih jelas.

## Penggunaan AI
- Alat yang dipakai: Kiro
- Bagian yang dibantu AI: Actually hampir semuanya ehe, mulai dari bikin diagram, penjelasan SOLID, sampai catatan minggu ini.
- Prompt utama: Seperti biasa saya akan bertanya mengenai minggu ini yang harus dikerjakan apa saja sih?, terus juga saya ada tanya mengenai error yang saya alami.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:  Untuk minggu ini tidak ada saya tolak ataupun diubah saran dari AI itu, karena menurut saya saran mereka masih bisa saya ambil bahkan membantu saya parah.
- Satu hal yang saya pahami lebih baik sekarang: Saya jadi lebih paham perbedaan aggregation dan composition. Ternyata aggregation itu hubungannya lebih longgar, sedangkan composition lebih kuat karena bagian dari objeknya bergantung sama keseluruhannya. Saya juga jadi lebih ngerti gimana penerapan OCP dan DIP di dalam kode.