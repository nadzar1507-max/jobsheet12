import java.util.Scanner;

public class internet23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("\nUji gagal : " + jumlahGagal);
        System.out.println("Rata-rata : " + rataRata);
        System.out.println("Status    : " + status);

        sc.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        if (jumlahBerhasil == 0) {
            return 0;
        }

        double total = 0;
        for (double nilai : hasilUji) {
            if (nilai > 0) {
                total += nilai;
            }
        }

        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}