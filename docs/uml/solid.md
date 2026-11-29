# Prinsip SOLID di Kode Aset Pinjam

Dua prinsip SOLID yang paling jelas terlihat di kode proyek ini adalah **OCP (Open/Closed Principle)** dan **DIP (Dependency Inversion Principle)**.

---

## 1. OCP – Open/Closed Principle

> *"Class harus terbuka untuk ekstensi, tapi tertutup untuk modifikasi."*

### Di mana terlihat

**Package `denda` — interface `AturanDenda` + class `DendaFlat` dan `DendaProgresif`**

```
kontrak/AturanDenda.java          (interface)
denda/DendaFlat.java              (implementasi 1)
denda/DendaProgresif.java         (implementasi 2)
```

### Alasannya

Interface `AturanDenda` mendefinisikan satu kontrak: `hitung(Aset aset, int hariTerlambat): long`. Class `DendaFlat` menghitung denda tetap per hari (langsung memanggil `aset.hitungDenda(hari)`), sedangkan `DendaProgresif` menghitung secara kumulatif — semakin lama telat, semakin mahal.

Kalau ke depannya ada aturan denda baru (misalnya denda diskon untuk mahasiswa berprestasi, atau denda harian yang naik eksponensial), saya tidak perlu menyentuh `DendaFlat` maupun `DendaProgresif` yang sudah ada. Cukup buat class baru yang mengimplementasikan `AturanDenda`. Kode lama tidak diubah → **tertutup untuk modifikasi**. Aturan baru bisa ditambah kapan saja → **terbuka untuk ekstensi**.

Contoh kode `DendaProgresif` yang mengikuti OCP:

```java
// Implementasi baru tanpa mengubah kode yang sudah ada
public class DendaProgresif implements AturanDenda {
    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (hariTerlambat <= 0) return 0;
        long total = 0;
        for (int i = 1; i <= hariTerlambat; i++) {
            total += aset.hitungDenda(i);  // akumulasi per hari
        }
        return total;
    }
}
```

---

## 2. DIP – Dependency Inversion Principle

> *"Modul tingkat tinggi tidak boleh bergantung pada modul tingkat rendah. Keduanya harus bergantung pada abstraksi."*

### Di mana terlihat

**Package `denda` — class `LayananDenda`**

```
denda/LayananDenda.java           (konteks/tingkat tinggi)
kontrak/AturanDenda.java          (abstraksi)
denda/DendaFlat.java              (detail/tingkat rendah)
denda/DendaProgresif.java         (detail/tingkat rendah)
```

### Alasannya

`LayananDenda` adalah kelas tingkat tinggi yang bertugas menghitung denda. Alih-alih membuat objek `DendaFlat` atau `DendaProgresif` sendiri di dalam konstruktornya, `LayananDenda` hanya mengenal interface `AturanDenda`. Strategi spesifik disuntikkan dari luar lewat konstruktor (*dependency injection*).

```java
// LayananDenda bergantung pada abstraksi, bukan implementasi konkret
public class LayananDenda {
    private final AturanDenda aturan;  // <-- interface, bukan DendaFlat/DendaProgresif

    public LayananDenda(AturanDenda aturan) {
        if (aturan == null) throw new IllegalArgumentException("Aturan denda tidak boleh null");
        this.aturan = aturan;
    }

    public long hitung(Aset aset, int hariTerlambat) {
        return aturan.hitung(aset, hariTerlambat);  // delegasi ke abstraksi
    }
}
```

Dampaknya sangat terasa saat pengujian: kita bisa menyuntikkan lambda `(aset, hari) -> 42L` sebagai aturan palsu (*test double*) tanpa harus membuat objek `DendaFlat` yang sesungguhnya. Ini persis yang dilakukan `Minggu10PatternTest`:

```java
assertThat(new LayananDenda((aset, hari) -> 42L).hitung(a, 3)).isEqualTo(42L);
```

Jika `LayananDenda` membuat `new DendaFlat()` sendiri di dalam, kita tidak bisa menggantinya saat pengujian — kelas menjadi kaku dan susah dites. DIP memutus ketergantungan keras itu.

---

## Ringkasan

| Prinsip | Kelas yang menunjukkan | Manfaat nyata |
|---------|------------------------|---------------|
| OCP | `AturanDenda`, `DendaFlat`, `DendaProgresif` | Aturan denda baru cukup tambah class baru, tidak ubah yang sudah ada |
| DIP | `LayananDenda` ↔ `AturanDenda` | Strategi denda bisa diganti tanpa recompile `LayananDenda`; mudah diuji dengan lambda |
