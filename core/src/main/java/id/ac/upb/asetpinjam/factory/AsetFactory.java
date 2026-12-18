package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Satu pintu membuat aset sesuai jenisnya. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     * Nama tingkat risiko dibaca tanpa peduli besar kecil huruf supaya pemanggil
     * tidak wajib hafal bentuk persis enum (lihat docs/asumsi.md A-08).
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Daftar atribut tidak boleh null");
        }
        switch (jenis) {
            case RUANG:
                butuhAtribut(jenis, atribut, 1);
                return new Ruang(kode, nama, angka("kapasitas ruang", atribut[0]));
            case LAPTOP:
                butuhAtribut(jenis, atribut, 2);
                return new Laptop(kode, nama, atribut[0], atribut[1]);
            case ALAT_LAB:
                butuhAtribut(jenis, atribut, 2);
                return new AlatLab(kode, nama, atribut[0], tingkatRisiko(atribut[1]));
            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal: " + jenis);
        }
    }

    private static void butuhAtribut(JenisAset jenis, String[] atribut, int jumlah) {
        if (atribut.length != jumlah) {
            throw new IllegalArgumentException(jenis + " butuh tepat " + jumlah
                    + " atribut tambahan, diterima " + atribut.length);
        }
    }

    private static int angka(String namaAtribut, String nilai) {
        try {
            return Integer.parseInt(nilai.trim());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(namaAtribut + " harus berupa angka, diterima: " + nilai);
        }
    }

    private static TingkatRisiko tingkatRisiko(String nilai) {
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException("Tingkat risiko tidak boleh kosong");
        }
        try {
            return TingkatRisiko.valueOf(nilai.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tingkat risiko tidak dikenal: " + nilai);
        }
    }
}

