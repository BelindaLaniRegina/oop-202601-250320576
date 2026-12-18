package id.ac.upb.asetpinjam.exception;

/** Minggu 9: kuota peminjaman laptop peminjam sudah habis. Pesan menyebut peminjam dan kuotanya. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Peminjam " + idPeminjam + " sudah memegang " + kuota
                + " laptop aktif sehingga mencapai kuota laptop " + kuota
                + "; pengajuan laptop baru ditolak");
    }
}

