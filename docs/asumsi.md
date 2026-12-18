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

## A-07: kuota dan penempatan jadwal
- Pertanyaan: Apakah DIAJUKAN dihitung dalam kuota laptop? Apakah DITOLAK/DIBATALKAN masih
  menempati jadwal?
- Keputusan: DIAJUKAN TIDAK dihitung dalam kuota laptop; kuota hanya menghitung laptop aktif
  berstatus DISETUJUI atau DIPINJAM. Peminjaman berstatus DITOLAK, DIBATALKAN, atau DIKEMBALIKAN
  tidak lagi menempati jadwal aset sehingga tidak memicu PeminjamanBentrokException.
- Alasan: Pengajuan belum tentu disetujui, jadi menghitungnya dalam kuota akan mengunci kesempatan
  peminjam padahal belum ada barang yang benar-benar dipegang. Sebaliknya, pengajuan yang ditolak
  atau dibatalkan tidak akan pernah memakai aset pada rentang waktunya, dan peminjaman yang sudah
  dikembalikan sudah melepas aset, jadi menyisakan slot itu kosong lebih adil bagi peminjam lain.
  Status DIAJUKAN, DISETUJUI, DIPINJAM, dan TERLAMBAT tetap menempati jadwal karena masih
  berpeluang atau sedang memakai aset.
- Dampak ke kode: Peminjaman.ubahStatus memakai daftar perpindahan sah dari docs/aturan-bisnis.md
  dan melempar StatusTidakSahException bila jalurnya tidak terdaftar; JadwalPeminjaman.bentrok
  melewati peminjaman berstatus DITOLAK/DIBATALKAN/DIKEMBALIKAN; JadwalPeminjaman.ajukan menghitung
  laptop aktif (DISETUJUI/DIPINJAM) milik peminjam yang sama sebelum melempar KuotaHabisException.
- Tes yang membuktikan: mahasiswa/KuotaDanStatusTest.pengajuanLaptopBelumMenghabiskanKuota,
  mahasiswa/KuotaDanStatusTest.laptopYangSudahDitolakAtauDikembalikanTidakMenghabiskanKuota,
  mahasiswa/KuotaDanStatusTest.peminjamanDitolakTidakMenempatiJadwal,
  mahasiswa/KuotaDanStatusTest.peminjamanDibatalkanTidakMenempatiJadwal,
  mahasiswa/KuotaDanStatusTest.peminjamanSudahDikembalikanTidakMenempatiJadwal,
  mahasiswa/KuotaDanStatusTest.statusAkhirTidakBisaPindahLagiDanStatusTetap

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
