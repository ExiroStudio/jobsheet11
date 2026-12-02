package jobsheet11;

import java.util.Scanner;

public class Kafe30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama anda : ");
        String nama = sc.nextLine();
        System.out.print("Apakah anda adalah member? (y/n) ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y") ? true : false;
        System.out.print("Masukkan jam kunjung : ");
        int jamKunjung = sc.nextInt();

        Menu(nama, isMember, jamKunjung);

        int[][] pilihanMenu = new int[1][2];
        pilihMenu(pilihanMenu, sc);
        int totalHarga = hitungTotalHarga30(pilihanMenu);

        System.out.print("Masukkan kode promo : ");
        String kodePromo = sc.nextLine();
        double diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        double totalBayar = totalHarga - diskon;
        System.out.println("Total harga awal untuk pesanan Anda: Rp" + totalHarga);
        System.out.println("Total diskon Anda\t: Rp" + diskon);
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        sc.close();
    }

    static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;
        if (kodePromo.equals("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }
        return (int) (total * persenDiskon) / 100;
    }

    static void pilihMenu(int[][] pilihanMenu, Scanner sc) {
        for (int i = 0; i < pilihanMenu.length; i++) {
            do {
                System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
                pilihanMenu[i][0] = sc.nextInt();
                if (pilihanMenu[i][0] < 1 || pilihanMenu[i][0] > 6) {
                    System.out.println("Menu tidak tersedia");
                }
            } while (pilihanMenu[i][0] < 1 || pilihanMenu[i][0] > 6);
            do {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                pilihanMenu[i][1] = sc.nextInt();
                if (pilihanMenu[i][1] < 1) {
                    System.out.println("Jumlah tidak valid");
                }
            } while (pilihanMenu[i][1] < 1);
            System.out.print("Ingin memesan lagi? (y/n) ");
            sc.nextLine();
            if (sc.nextLine().equalsIgnoreCase("y")) {
                int[][] temp = pilihanMenu;
                pilihanMenu = new int[temp.length + 1][2];
                for (int j = 0; j < temp.length; j++) {
                    pilihanMenu[j][0] = temp[j][0];
                    pilihanMenu[j][1] = temp[j][1];
                }
            }
        }
    }

    static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("====== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam\t - Rp 15,000");
        System.out.println("2. Cappuccino\t - Rp 20,000");
        System.out.println("3. Latte\t - Rp 33,000");
        System.out.println("4. Teh Tarik\t - Rp 15,000");
        System.out.println("5. Roti Bakar\t - Rp 15,000");
        System.out.println("6. Mie Goreng\t - Rp 15,000");
        System.out.println("============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");

    }

    public static int hitungTotalHarga30(int[][] pilihanMenu) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };
        int hargaTotal = 0;
        for (int i = 0; i < pilihanMenu.length; i++) {
            hargaTotal += hargaItems[pilihanMenu[i][0] - 1] * pilihanMenu[i][1];
        }
        return hargaTotal;
    }

}
