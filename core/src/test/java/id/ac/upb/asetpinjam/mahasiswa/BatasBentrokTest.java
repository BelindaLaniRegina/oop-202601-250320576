package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week7")
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulaiTidakBentrok() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-1"), 11, 13))).isFalse();
    }

    @Test
    void mulaiBaruSamaDenganSelesaiLamaTidakBentrok() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 13, 15));
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-1"), 11, 13))).isFalse();
    }

    @Test
    void tumpangTindihBentrok() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-1"), 10, 12))).isTrue();
    }

    @Test
    void terkandungBentrok() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 10, 11));
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-1"), 9, 12))).isTrue();
    }

    @Test
    void asetBedaTidakBentrok() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        assertThat(j.bentrok(pinjam("2", peminjam("P2"), ruang("R-2"), 9, 11))).isFalse();
    }

    @Test
    void perAsetUrutanTerjaga() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 10, 11));
        j.tambah(pinjam("2", peminjam("P1"), ruang("R-1"), 8, 9));
        assertThat(j.perAset().get("R-1")).extracting(x -> x.getId()).containsExactly("1", "2");
    }

    @Test
    void semuaUrutMulaiMengembalikanSalinan() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("b", peminjam("P1"), ruang("R-2"), 11, 12));
        j.tambah(pinjam("a", peminjam("P1"), ruang("R-1"), 8, 9));
        j.semuaUrutMulai().clear();
        assertThat(j.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void mulaiSamaTetapAman() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("x", peminjam("P1"), ruang("R-1"), 8, 9));
        j.tambah(pinjam("y", peminjam("P1"), ruang("R-2"), 8, 10));
        assertThat(j.semuaUrutMulai()).extracting(x -> x.getId()).containsExactlyInAnyOrder("x", "y");
    }
}
