package jobsheet11;
import java.util.Scanner;
public class RekapLaundry30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahLayanan, jumlahHari;
        do {
            System.out.print("Masukkan jumlah layanan : ");
            jumlahLayanan = sc.nextInt();
            if (jumlahLayanan < 1) {
                System.out.println("Jumlah layanan tidak valid");
            }
        } while (jumlahLayanan < 1);

        do {
            System.out.print("Masukkan jumlah hari : ");
            jumlahHari = sc.nextInt();
            if (jumlahHari < 1) {
                System.out.println("Jumlah hari tidak valid");
            }
        } while (jumlahHari < 1);
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(layanan, hargaPerKg, sc);
        inputData(data, layanan, sc);
        tampilTabel(data, layanan, hargaPerKg);

        System.out.println("\n=== Total Berat per Layanan (" + jumlahHari + " Hari) ===");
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
        System.out.printf("Hari tersibuk : Hari ke-%d (%d kg)\n", (indexHariSibuk + 1), totalHariSibuk);

        System.out.println("\n=== Rekap Pendapatan (" + jumlahHari + " Hari) ===");
        tampilPendapatan(data, layanan, hargaPerKg);

        sc.close();
    }

    static void inputLayanan(String[] layanan, int[] hargaPerKg, Scanner sc) {
        System.out.println("\n=== Input Data Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            layanan[i] = sc.nextLine();
            do {
                System.out.print("Harga per kg layanan " + layanan[i] + " : ");
                hargaPerKg[i] = sc.nextInt();
                if (hargaPerKg[i] < 0) {
                    System.out.println("Harga tidak valid");
                }
            } while (hargaPerKg[i] < 0);
            sc.nextLine();
        }
    }

    static void inputData(int[][] data, String[] layanan, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                do {
                    System.out.print("Hari ke-" + (j + 1) + " : ");
                    data[i][j] = sc.nextInt();
                    if (data[i][j] < 0) {
                        System.out.println("Berat cucian tidak valid");
                    }
                } while (data[i][j] < 0);
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=========================== REKAP BERAT CUCIAN (KG) ===========================");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-11s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%,-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-11d", data[i][j]);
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
        System.out.printf("%-15s : Rp%,d\n", "Total " + data[0].length + " Hari", totalPendapatan);
    }
}