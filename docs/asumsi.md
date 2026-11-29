# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: TIDAK bentrok. Rentang dianggap setengah terbuka [mulai, selesai), sehingga selesai satu
  peminjaman yang tepat sama dengan mulai peminjaman berikutnya tidak tumpang tindih.
- Alasan: Dalam sistem peminjaman nyata, begitu jam pengembalian tercatat, aset langsung bisa
  dipakai orang berikutnya. Menyatakan itu "bentrok" akan membuat slot yang rapat tidak bisa diisi,
  padahal tidak ada konflik sumber daya yang sebenarnya.
- Dampak ke kode: JadwalPeminjaman.bentrok() menggunakan kondisi
  `baru.getMulai().isBefore(ada.getSelesai()) && ada.getMulai().isBefore(baru.getSelesai())`
  (interval terbuka di kedua ujung), sehingga ujung yang persis bersentuhan lolos dari cek.
- Tes yang membuktikan: BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok,
  BatasBentrokTest.mulaiBaruTepatSaatSelesaiLamaTidakBentrok

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
