# Laporan Singkat Minggu 10: Design Pattern dan Testing

## Tujuan dan ruang lingkup
Minggu ini saya melengkapi method `AsetFactory.buat` sebagai pintu tunggal pembuatan aset dari jenisnya, memastikan `LayananDenda` benar-benar menerima strategi `AturanDenda` lewat konstruktor (sudah berjalan sejak minggu 6 dan tinggal saya rangkul), lalu menulis tes buatan sendiri di folder `mahasiswa/`.

## Desain
Pola Factory dipakai karena pemanggil hanya tahu jenis aset dan deretan atribut teks, sementara detail konstruktor tiap subclass tidak perlu bocor keluar. Pola Strategy dipakai di `LayananDenda`: kelas ini hanya bergantung pada abstraksi `AturanDenda`, sehingga `DendaFlat`, `DendaProgresif`, atau strategi lambda apa pun bisa disuntikkan tanpa mengubah kelas tersebut. Validasi masukan teks (jumlah atribut, angka kapasitas, nama enum risiko) saya taruh di helper kecil dalam `AsetFactory` supaya alur method utamanya tetap pendek.

## Hasil
`.\scripts\uji.ps1` hijau untuk tes minggu 1 sampai 10, termasuk `Minggu10PatternTest` dan `mahasiswa/PolaPabrikDendaTest`. Commit: `minggu-10: factory, strategy, dan tes buatan sendiri`.

## Tes yang menurut saya paling penting dan kenapa
1. Validasi jumlah dan isi atribut factory. Factory adalah gerbang masuk data dari luar, jadi kalau gerbang ini bocor, satu masukan jelek bisa menjadi aset yang setengah jadi.
2. `layananDendaStrategiBisaDigantiTanpaUbahKelas`. Tes ini yang membuktikan Strategy benar-benar dipakai, bukan cuma ada interface-nya: hasil berubah hanya karena objek strategi yang disuntikkan berbeda.
3. `dendaProgresifNolSaatTepatWaktuDanTidakTurun`. Rumus progresif itu keputusan saya, jadi sifat minimalnya (0 saat tepat waktu, tidak lebih murah dari flat, tidak turun saat hari bertambah) wajib saya kunci lewat tes supaya tidak diam-diam berubah.
4. `batasWaktuBentrokMasihSesuaiAsumsiA01`. Keputusan batas bersentuhan tidak dianggap bentrok adalah asumsi paling sering dipakai aturan jadwal; tes ini menjaga agar refactor apa pun di masa depan tidak melanggarnya.

## Manfaat testing yang saya rasakan
Sebelum ada tes ini, saya hanya bisa menebak perubahan kecil tidak merusak apa-apa. Sekarang setelah refactor `bentrok` minggu lalu dan menambah factory minggu ini, seluruh keputusan lama tetap dijaga tes minggu 7 dan 9 yang otomatis ikut berjalan lagi. Tes juga memaksa saya menuliskan aturan yang tadinya hanya ada di kepala, misalnya kapasitas nol ditolak, sehingga aturannya jadi bisa dibaca ulang oleh saya sendiri minggu depan.

## Kendala dan solusi
Kendala utamanya adalah menulis tes untuk kondisi gagal: saya harus memikirkan masukan jahat seperti "banyak", "SANGAT-TINGGI", dan array atribut yang terlalu panjang satu per satu. Solusinya saya kelompokkan jadi beberapa method tes per jenis kegagalan supaya penyebab gagalnya mudah dikenali saat tes merah.

## Refleksi
Bila mengulang, saya akan menulis tes buatan sendiri sejak minggu-minggu awal, bukan menumpuknya saat aturan sudah banyak, karena menulis tes setelah kode terasa seperti membenarkan, bukan menyetel desain.
