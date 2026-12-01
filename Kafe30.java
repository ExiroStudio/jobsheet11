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
        System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        sc.close();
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

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = { 15000, 20000, 22000, 12000, 10000, 18000 };
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
}
