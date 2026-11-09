# Catatan Minggu 5 : Abstraction

## Yang saya kerjakan
Yang saya kerjakan di minggu ini tidak sebanyak apa yang saya kerjakan di minggu 4. Di minggu ini saya hanya menerapkan konsep abstraction dengan cara mengubah class Aset menjadi abstract clas dan implementasikan method bisaDipinjam() dari interface DapatDipinjam. Terus saya juga ada ngubah method hitungDenda() jadi abstract biat tiap-tiap subclass bisa nentuin hitungan denganya masing-masing. Selain itu semua, saya juga ada ngimplmentasiin interface AturanDenda di class DendaFlat sama DendaProgresif.

## Keputusan desain
Untuk keputusan desain kali ini saya ada memakai abstract class untuk Aset biar class itu bisa menjadi dasar untuk beberapa jenis aset kayak Laptop, AlatLab, dan Ruang. Lalu untuk aturan denda progresif saya pilih metode penjumlahan denda secara kumulatif dimana  maksudnya denda tiap harinya dijumlahkan dari hari pertama sampai keterlambatan terakhir.

## Kendala
Kendala yang saya alami di minggu kelima ini yaitu saya masih ada bingung dalam menentukan rumus perhitungan denda agar sesuai dengan ketentuan tugas. Saya harus mastiin terlebih dahulu jumlah denda terus meningkat seiring bertambahnya hari keterlambatan dan tidak lebih murah dibandingkan denda flat.

## Penggunaan AI
- Alat yang dipakai: chatGPT dan Claude
- Bagian yang dibantu AI: Actually hampir semuanya ehe, spesifically ada dibagian DendaFlat dan DendaProgresif.
- Prompt utama: Gimana sih cara mengimplementasi method bisaDipinjam() sesuai sama keterntuannya?, Gimana sih cara buat perhitungan denda progresif sesuai sama apa yang menjadi aturan pengujiannya?, Lalu saya juga ada menannyakan error yang saya alami.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Untuk minggu ini saya hanya menolak satu saran dari AI, dimana ada suatu error yag saya tanyakan ke dia tetapi dia malah suruh ngubah isi dari suatu subclass yang sebenarnya tidak ada kaitannya dengan permasalah error tersebut sepengetahuan saya. Jadi saya mengubah saran dari AI tersebut dan sampai akhirnya saya mendapatkan hasil yang sesuai dengan keinginan saya.
- Satu hal yang saya pahami lebih baik sekarang: Saya jadi lebih memahami lebih baik mengenai abstract class. Dimana ternyata abstract class dapat digunakan sebagai kerangka dasar buat subclass. Terus juga ternyata interface digunain buat netapin perilaku apa yang harus diimplementasiin sama masing-masing class.
