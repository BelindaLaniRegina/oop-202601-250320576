package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.laptop;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.StatusTidakSahException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tes keputusan docs/asumsi.md A-07 (minggu 9): DIAJUKAN tidak dihitung kuota,
 * status akhir (DITOLAK/DIBATALKAN/DIKEMBALIKAN) tidak lagi menempati jadwal.
 */
@Tag("week9")
class KuotaDanStatusTest {

    @Test
    void pengajuanLaptopBelumMenghabiskanKuota() {
        int kuota = Varian.aktif().kuotaLaptop;
        var j = new JadwalPeminjaman(kuota);
        var budi = peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            j.tambah(pinjam("k" + i, budi, laptop("L-" + i), 8, 9));
        }
        assertThatCode(() -> j.ajukan(pinjam("lagi", budi, laptop("L-LAGI"), 10, 11)))
                .doesNotThrowAnyException();
    }

    @Test
    void laptopYangSudahDitolakAtauDikembalikanTidakMenghabiskanKuota() {
        int kuota = Varian.aktif().kuotaLaptop;
        var j = new JadwalPeminjaman(kuota);
        var budi = peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            Peminjaman p = pinjam("k" + i, budi, laptop("L-" + i), 8, 9);
            p.setStatusDariPenyimpanan(i == 1 ? StatusPeminjaman.DITOLAK
                    : StatusPeminjaman.DIKEMBALIKAN);
            j.tambah(p);
        }
        assertThatCode(() -> j.ajukan(pinjam("lagi", budi, laptop("L-LAGI"), 8, 9)))
                .doesNotThrowAnyException();
    }

    @Test
    void kuotaBaruTerhitungSetelahDisetujui() {
        int kuota = Varian.aktif().kuotaLaptop;
        var j = new JadwalPeminjaman(kuota);
        var budi = peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            Peminjaman p = pinjam("k" + i, budi, laptop("L-" + i), 8, 9);
            p.setStatusDariPenyimpanan(StatusPeminjaman.DISETUJUI);
            j.tambah(p);
        }
        assertThatThrownBy(() -> j.ajukan(pinjam("lebih", budi, laptop("L-LEBIH"), 10, 11)))
                .isInstanceOf(KuotaHabisException.class);
    }

    @Test
    void peminjamanDitolakTidakMenempatiJadwal() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman ditolak = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);
        ditolak.setStatusDariPenyimpanan(StatusPeminjaman.DITOLAK);
        j.tambah(ditolak);
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-1"), 10, 12))).isFalse();
        assertThatCode(() -> j.ajukan(pinjam("2", peminjam("P2"), ruang("R-1"), 10, 12)))
                .doesNotThrowAnyException();
    }

    @Test
    void peminjamanDibatalkanTidakMenempatiJadwal() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman batal = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);
        batal.setStatusDariPenyimpanan(StatusPeminjaman.DIBATALKAN);
        j.tambah(batal);
        assertThatCode(() -> j.ajukan(pinjam("2", peminjam("P2"), ruang("R-1"), 9, 11)))
                .doesNotThrowAnyException();
    }

    @Test
    void peminjamanSudahDikembalikanTidakMenempatiJadwal() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman selesai = pinjam("1", peminjam("P1"), ruang("R-1"), 8, 9);
        selesai.setStatusDariPenyimpanan(StatusPeminjaman.DIKEMBALIKAN);
        j.tambah(selesai);
        assertThatCode(() -> j.ajukan(pinjam("2", peminjam("P2"), ruang("R-1"), 8, 9)))
                .doesNotThrowAnyException();
    }

    @Test
    void statusAkhirTidakBisaPindahLagiDanStatusTetap() {
        Peminjaman selesai = pinjam("1", peminjam("P1"), ruang("R-1"), 8, 9);
        selesai.setStatusDariPenyimpanan(StatusPeminjaman.DIKEMBALIKAN);
        assertThatThrownBy(() -> selesai.ubahStatus(StatusPeminjaman.DIAJUKAN))
                .isInstanceOf(StatusTidakSahException.class)
                .hasMessageContaining("DIKEMBALIKAN")
                .hasMessageContaining("DIAJUKAN");
        assertThat(selesai.getStatus()).isEqualTo(StatusPeminjaman.DIKEMBALIKAN);
    }

    @Test
    void jalurPanjangSampaiTerlambatLaluKembali() {
        Peminjaman p = pinjam("1", peminjam("P1"), ruang("R-1"), 8, 9);
        p.ubahStatus(StatusPeminjaman.DISETUJUI);
        p.ubahStatus(StatusPeminjaman.DIPINJAM);
        p.ubahStatus(StatusPeminjaman.TERLAMBAT);
        p.ubahStatus(StatusPeminjaman.DIKEMBALIKAN);
        assertThat(p.getStatus()).isEqualTo(StatusPeminjaman.DIKEMBALIKAN);
    }
}

