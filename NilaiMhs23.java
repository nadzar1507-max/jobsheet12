import java.util.Scanner;

public class NilaiMhs23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Masukkan nilai Kuis (0-100): ");
            double uts = inputNilaiValid(sc, "Masukkan nilai UTS (0-100): ");
            double uas = inputNilaiValid(sc, "Masukkan nilai UAS (0-100): ");

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                totalTugas += inputNilaiValid(sc, "Masukkan nilai Tugas ke-" + (i + 1) + " (0-100): ");
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.println("\nNama       : " + nama);
            System.out.println("Nilai Akhir: " + na);
            System.out.println("Status     : " + status);

            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();
            System.out.println();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("Rekap Kelas");
        System.out.println("Jumlah mahasiswa  : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }

    public static double inputNilaiValid(Scanner sc, String pesan) {
        double nilai;
        do {
            System.out.print(pesan);
            nilai = sc.nextDouble();
            sc.nextLine();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}
