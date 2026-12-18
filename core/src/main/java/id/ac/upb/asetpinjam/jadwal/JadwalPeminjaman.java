package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * True jika {@code baru} bentrok dengan peminjaman yang masih menempati jadwal untuk ASET YANG SAMA.
     *
     * <p>Batas waktu: selesai sama dengan mulai TIDAK dianggap bentrok, karena aset dianggap
     * sudah dikembalikan tepat pada jam itu dan bisa langsung dipakai peminjam berikutnya
     * (lihat docs/asumsi.md A-01). Peminjaman berstatus DITOLAK, DIBATALKAN, atau DIKEMBALIKAN
     * sudah tidak menempati jadwal sehingga diabaikan (docs/asumsi.md A-07).
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman ada : daftar) {
            if (!masihMenempatiJadwal(ada)) {
                continue;
            }
            if (!ada.getAset().getKode().equals(baru.getAset().getKode())) {
                continue;
            }
            boolean tumpangTindih = baru.getMulai().isBefore(ada.getSelesai())
                    && ada.getMulai().isBefore(baru.getSelesai());
            if (tumpangTindih) {
                return true;
            }
        }
        return false;
    }

    /** Semua peminjaman, diurutkan menurut waktu mulai (Comparator membandingkan getMulai). */
    public List<Peminjaman> semuaUrutMulai() {
        return daftar.stream()
                .sorted(Comparator.comparing(Peminjaman::getMulai))
                .collect(Collectors.toList());
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> peta = new HashMap<>();
        for (Peminjaman p : daftar) {
            peta.computeIfAbsent(p.getAset().getKode(), k -> new ArrayList<>()).add(p);
        }
        return peta;
    }

    /** Hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * Periksa dulu, baru tambahkan. Semua pemeriksaan gagal berarti pengajuan ditolak dan
     * jadwal tidak berubah sama sekali.
     *
     * <p>Bentrok dengan peminjaman yang masih menempati jadwal pada aset yang sama:
     * PeminjamanBentrokException. Peminjam sudah memegang {@link #kuotaLaptop()} laptop yang
     * aktif (status DISETUJUI atau DIPINJAM) lalu mengajukan laptop lagi: KuotaHabisException.
     * Pengajuan berstatus DIAJUKAN belum dihitung dalam kuota (docs/asumsi.md A-07).
     */
    public void ajukan(Peminjaman baru) {
        if (baru == null) {
            throw new IllegalArgumentException("peminjaman yang diajukan tidak boleh null");
        }
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(baru.getAset().getKode());
        }
        if (baru.getAset().getJenis() == JenisAset.LAPTOP
                && laptopAktifMilik(baru.getPeminjam().id()) >= kuotaLaptop()) {
            throw new KuotaHabisException(baru.getPeminjam().id(), kuotaLaptop());
        }
        tambah(baru);
    }

    /** Status yang masih mengikat aset pada jadwal. DITOLAK/DIBATALKAN/DIKEMBALIKAN sudah lepas. */
    private static boolean masihMenempatiJadwal(Peminjaman p) {
        return p.getStatus() != StatusPeminjaman.DITOLAK
                && p.getStatus() != StatusPeminjaman.DIBATALKAN
                && p.getStatus() != StatusPeminjaman.DIKEMBALIKAN;
    }

    /** Banyak laptop berstatus DISETUJUI atau DIPINJAM yang sedang dipegang peminjam tersebut. */
    private int laptopAktifMilik(String idPeminjam) {
        int jumlah = 0;
        for (Peminjaman p : daftar) {
            if (p.getPeminjam().id().equals(idPeminjam)
                    && p.getAset().getJenis() == JenisAset.LAPTOP
                    && (p.getStatus() == StatusPeminjaman.DISETUJUI
                    || p.getStatus() == StatusPeminjaman.DIPINJAM)) {
                jumlah++;
            }
        }
        return jumlah;
    }
}


