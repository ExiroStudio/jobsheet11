package jobsheet11;
import java.util.Scanner;
public class RekapLaundry30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] layanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
        String[] hari = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari, sc);
        tampilTabel(data, layanan, hargaPerKg, hari);

        System.out.println("\n=== Total Berat per Layanan (6 Hari) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s : %d kg\n", layanan[i], totalPerLayanan(data, i));
        }

        System.out.println("\n=== Layanan dengan Berat Tertinggi ===");
        tampilLayananTertinggi(data, layanan);

        int indexHariSibuk = hariTersibuk(data);
        int totalHariSibuk = 0;
        for (int i = 0; i < data.length; i++) {
            totalHariSibuk += data[i][indexHariSibuk];
        }
        System.out.println("\n=== Hari Tersibuk ===");
        System.out.printf("Hari tersibuk : %s (%d kg)\n", hari[indexHariSibuk], totalHariSibuk);

        System.out.println("\n=== Rekap Pendapatan (6 Hari) ===");
        tampilPendapatan(data, layanan, hargaPerKg);

        sc.close();
    }

    static void inputData(int[][] data, String[] layanan, String[] hari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                do {
                    System.out.print(hari[j] + " : ");
                    data[i][j] = sc.nextInt();
                    if (data[i][j] < 0) {
                        System.out.println("Berat cucian tidak valid");
                    }
                } while (data[i][j] < 0);
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg, String[] hari) {
        System.out.println("=========================== REKAP BERAT CUCIAN (KG) ===========================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-9s", h);
        }
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%,-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("===============================================================================");
    }

    static int totalPerLayanan(int[][] data, int index) {
        int total = 0;
        for (int i = 0; i < data[index].length; i++) {
            total += data[index][i];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int maxTotal = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int total = totalPerLayanan(data, i);
            if (total > maxTotal) {
                maxTotal = total;
                idxTertinggi = i;
            }
        }
        System.out.printf("Layanan tertinggi : %s (%d kg)\n", layanan[idxTertinggi], maxTotal);
    }

    static int hariTersibuk(int[][] data) {
        int indexTerbesar = 0;
        int berat = -1;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > berat) {
                berat = totalHari;
                indexTerbesar = j;
            }
        }
        return indexTerbesar;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s : Rp%,d\n", layanan[i], pendapatan);
        }
        System.out.println("-------------------------------------");
        System.out.printf("%-15s : Rp%,d\n", "Total 6 Hari", totalPendapatan);
    }
}