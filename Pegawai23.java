import java.util.Scanner;

public class Pegawai23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }

        int[] totalPerHari = new int[5];

        System.out.println("Rekap Per Pegawai");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println("Pegawai: " + namaPegawai[i]
                    + " | Total: " + totalJam
                    + " | Terbanyak: " + jamTerbanyak
                    + " | Status: " + statusLembur);
        }

        int hariTertinggi = 0;
        for (int j = 1; j < 5; j++) {
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }

        System.out.println("Rekap Total Per Hari");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + (hariTertinggi + 1));

        sc.close();
    }

    public static int cariJamTerbanyak(int[] jamSatuPegawai) {
        int terbanyak = jamSatuPegawai[0];
        for (int i = 1; i < jamSatuPegawai.length; i++) {
            if (jamSatuPegawai[i] > terbanyak) {
                terbanyak = jamSatuPegawai[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}
