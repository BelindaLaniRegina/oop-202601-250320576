package id.ac.upb.asetpinjam.exception;

/** Minggu 9: jadwal peminjaman bentrok. Pesan menyebut aset yang bentrok. */
public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException(String kodeAset) {
        super("Pengajuan ditolak karena bentrok dengan jadwal aset " + kodeAset
                + " pada rentang waktu yang sama");
    }

    public PeminjamanBentrokException(String kodeAset, String idPeminjamanBentrok) {
        super("Pengajuan ditolak karena bentrok dengan peminjaman " + idPeminjamanBentrok
                + " pada aset " + kodeAset + " di rentang waktu yang sama");
    }
}

