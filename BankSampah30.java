package jobsheet11;

import java.util.Scanner;

public class BankSampah30 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n;
        final double HARGA_PER_KG = 3000;

        do {
            System.out.print("Masukkan jumlah nasabah : ");
            n = sc.nextInt();
            if (n < 1) {
                System.out.println("Jumlah nasabah tidak valid");
            }
        } while (n < 1);

        double[] setoran = inputSetoran(n);

        System.out.println("\n=== Daftar Setoran Nasabah ===");
        tampilSetoran(setoran);

        System.out.println("\n=== Saldo Setiap Nasabah ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.printf("Saldo nasabah ke-%d : Rp%.2f\n", (i + 1), saldo);
        }

        double total = totalSetoran(setoran);
        int indeksTerbanyak = nasabahTerbanyak(setoran);

        System.out.println("\n=== Ringkasan ===");
        System.out.printf("Total berat setoran : %.2f kg\n", total);
        System.out.printf("Total saldo keseluruhan : Rp%.2f\n", hitungSaldo(total, HARGA_PER_KG));
        System.out.printf("Nasabah dengan setoran terbanyak : Nasabah ke-%d (%.2f kg)\n", (indeksTerbanyak + 1),
                setoran[indeksTerbanyak]);

        sc.close();
    }

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < setoran.length; i++) {
            do {
                System.out.print("Masukkan setoran nasabah ke-" + (i + 1) + " (kg) : ");
                setoran[i] = sc.nextDouble();
                if (setoran[i] < 0) {
                    System.out.println("Berat setoran tidak valid");
                }
            } while (setoran[i] < 0);
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Berat setoran nasabah ke-%d : %.2f kg\n", (i + 1), setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        double terbanyak = setoran[0];
        int index = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > terbanyak) {
                terbanyak = setoran[i];
                index = i;
            }
        }
        return index;
    }
}