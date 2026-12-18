# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Minggu ini saya mengisi `AsetFactory.buat` supaya bisa membuat Ruang, Laptop, atau AlatLab dari satu panggilan dengan atribut berupa teks, lengkap dengan validasi jumlah atribut, angka kapasitas, dan nama tingkat risiko. `LayananDenda` saya periksa ulang dan ternyata sudah menerapkan Strategy dengan benar karena aturan denda sudah disuntikkan lewat konstruktor sejak minggu 6, jadi tinggal saya pastikan strategi null tetap ditolak. Selain itu saya menulis sepuluh tes buatan sendiri di `mahasiswa/PolaPabrikDendaTest.java` yang menutup factory, strategy, denda progresif, dan keputusan bentrok batas waktu, lalu saya tulis laporan singkat di docs/laporan-minggu-10.md.

## Keputusan desain
Factory saya buat sebagai satu-satunya tempat memvalidasi masukan teks sebelum sampai ke konstruktor model, karena lebih mudah menjaga satu gerbang daripada menabur validasi ke mana-mana. Nama tingkat risiko saya baca tanpa peduli besar kecil huruf supaya "tinggi" dan "TINGGI" sama-sama diterima, tapi nama yang memang tidak dikenal tetap ditolak. Untuk tes, saya pilih yang menutup jalur gagal factory, pergantian strategi denda tanpa mengubah kelas, sifat denda progresif, dan bentrok batas waktu, karena semuanya menjaga keputusan di docs/asumsi.md supaya tidak berubah diam-diam.

## Kendala
Yang paling melelahkan adalah memikirkan masukan jahat untuk tes, seperti kapasitas "banyak", kapasitas nol, risiko "SANGAT-TINGGI", sampai jumlah atribut yang kurang atau lebih. Saya juga sempat lupa mengimpor kelas Laptop di factory sampai kompilasi menegur. Solusinya saya kelompokkan tes per jenis kegagalan dan selalu menjalankan scripts/uji.ps1 sebelum menganggap selesai.

## Penggunaan AI
- Alat yang dipakai: Kiro CLI (Claude)
- Bagian yang dibantu AI: isi AsetFactory.buat beserta helper validasinya, tes mahasiswa/PolaPabrikDendaTest, entri A-08 di docs/asumsi.md, laporan minggu 10, dan catatan ini.
- Prompt utama: (1) "Kerjakan minggu-10 sesuaikan pengerjaan pada file docs/minggu-10.md untuk hasil pengerjaan pada file catatan/minggu-10.md" (2) saya minta AI memastikan tes buatan sendiri benar minimal delapan dan mencakup keputusan asumsi.md, lalu menjalankan uji.ps1 sampai hijau.
- Yang saya ubah atau tolak dari saran AI: saran awal daftar impornya kurang satu kelas sehingga tidak dikompilasi, saya perbaiki sendiri dan menjadikan itu pengingat untuk selalu kompilasi dulu. Keputusan menerima nama enum huruf kecil tetap saya yang ambil lalu dicatat di asumsi.md.
- Satu hal yang saya pahami lebih baik sekarang: Strategy terasa nyata bukan saat interface-nya dibuat, tetapi saat satu tes membuktikan hasil berubah hanya karena objek strategi yang disuntikkan berbeda, tanpa satu baris pun di kelas layanannya berubah.

