package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tes buatan sendiri untuk minggu 10: pola Factory (AsetFactory.buat), pola Strategy
 * (LayananDenda dengan AturanDenda yang disuntikkan), plus keputusan docs/asumsi.md
 * A-01 (bentrok batas waktu) dan A-08 (cara factory membaca atribut).
 */
@Tag("week10")
class PolaPabrikDendaTest {

    @Test
    void factoryRuangMembawaKapasitasDanJenis() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "80");
        assertThat(a).isInstanceOf(Ruang.class);
        assertThat(((Ruang) a).getKapasitas()).isEqualTo(80);
        assertThat(a.getJenis()).isEqualTo(JenisAset.RUANG);
        assertThat(a.bisaDipinjam()).isTrue();
    }

    @Test
    void factoryLaptopMembawaSpesifikasiDanInventaris() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i7/32GB", "INV-7");
        assertThat(a).isInstanceOf(Laptop.class);
        assertThat(((Laptop) a).getSpesifikasi()).isEqualTo("i7/32GB");
        assertThat(((Laptop) a).getNomorInventaris()).isEqualTo("INV-7");
    }

    @Test
    void factoryAlatLabMenerimaRisikoHurufKecil() {
        Aset a = AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab Fisika", "tinggi");
        assertThat(a).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) a).getLaboratorium()).isEqualTo("Lab Fisika");
        assertThat(((AlatLab) a).getTingkatRisiko()).isEqualTo(TingkatRisiko.TINGGI);
    }

    @Test
    void factoryMenolakJumlahAtributSalahUntukTiapJenis() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "20", "extra"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "L", "hanya-satu"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "A", "Lab", "TINGGI", "extra"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakKapasitasBukanAngkaAtauTidakPositif() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "banyak"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "-5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryMenolakJenisNullDanRisikoTidakDikenal() {
        assertThatThrownBy(() -> AsetFactory.buat(null, "X", "Y"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "A", "Lab", "SANGAT-TINGGI"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L-1", "L", " "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaStrategiBisaDigantiTanpaUbahKelas() {
        Aset ruang = AsetFactory.buat(JenisAset.RUANG, "R-1", "Aula", "80");
        assertThat(new LayananDenda((aset, hari) -> 42L).hitung(ruang, 3)).isEqualTo(42L);
        assertThat(new LayananDenda(new DendaFlat()).hitung(ruang, 3)).isEqualTo(ruang.hitungDenda(3));
        assertThat(new LayananDenda(new DendaProgresif()).hitung(ruang, 3))
                .isGreaterThan(ruang.hitungDenda(3));
    }

    @Test
    void layananDendaMenolakStrategiNull() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void dendaProgresifNolSaatTepatWaktuDanTidakTurun() {
        Aset alat = AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab Kimia", "sedang");
        LayananDenda layanan = new LayananDenda(new DendaProgresif());
        assertThat(layanan.hitung(alat, 0)).isZero();
        long tiga = layanan.hitung(alat, 3);
        long sepuluh = layanan.hitung(alat, 10);
        assertThat(tiga).isGreaterThanOrEqualTo(new LayananDenda(new DendaFlat()).hitung(alat, 3));
        assertThat(sepuluh).isGreaterThanOrEqualTo(tiga);
    }

    @Test
    void batasWaktuBentrokMasihSesuaiAsumsiA01() {
        var j = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        j.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        assertThatCode(() -> j.ajukan(pinjam("2", peminjam("P2"), ruang("R-1"), 11, 13)))
                .doesNotThrowAnyException();
        assertThatThrownBy(() -> j.ajukan(pinjam("3", peminjam("P3"), ruang("R-1"), 10, 12)))
                .hasMessageContaining("R-1");
    }
}

