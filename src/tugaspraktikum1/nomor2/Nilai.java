package tugaspraktikum1.nomor2;

/**
 *
 * @author Defry Ananta
 */

public class Nilai {
    String npm;
    String nama;
    double absen;
    double tugas;
    double uts;
    double uas;

    // Constructor Nilai()
    Nilai(String npm, String nama, double absen, double tugas, double uts, double uas) {
        this.npm = npm;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    // Method CetakNilai()
    void CetakNilai() {
        double nilaiAkhir = (absen * 0.10) + (tugas * 0.20) + (uts * 0.30) + (uas * 0.40);

        System.out.println("NPM : " + npm);
        System.out.println("Nama : " + nama);
        System.out.println("Nilai Absen [10%] : " + absen);
        System.out.println("Nilai Tugas [20%] : " + tugas);
        System.out.println("Nilai UTS [30%] : " + uts);
        System.out.println("Nilai UAS [40%] : " + uas);
        System.out.println("Nilai Akhir : " + nilaiAkhir);
    }
}