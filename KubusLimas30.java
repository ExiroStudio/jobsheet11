package jobsheet11;

import java.util.Scanner;

public class KubusLimas30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean stop = false;
        do {
            Menu();
            System.out.print("Masukkan menu perhitungan : ");
            int menu = sc.nextInt();
            int sisi, luasPermukaan, volume, luas, tinggi;
            double volumeLimas;
            switch (menu) {
                case 0:
                    stop = true;
                    break;
                case 1:
                    System.out.print("Masukkan nilai sisi : ");
                    sisi = sc.nextInt();
                    luas = luasPersegi(sisi);
                    System.out.println("Nilai Luas Persegi : " + luas);
                    break;
                case 2:
                    System.out.print("Masukkan nilai sisi : ");
                    sisi = sc.nextInt();
                    volume = volumeKubus(sisi);
                    System.out.println("Nilai Volume Kubus : " + volume);
                    break;
                case 3:
                    System.out.print("Masukkan nilai sisi : ");
                    sisi = sc.nextInt();
                    luasPermukaan = luasPermukaanKubus(sisi);
                    System.out.println("Nilai Luas Permukaan Kubus : " + luasPermukaan);
                    break;
                case 4:
                    System.out.print("Masukkan nilai sisi : ");
                    sisi = sc.nextInt();
                    System.out.print("Masukkan nilai tinggi : ");
                    tinggi = sc.nextInt();
                    volumeLimas = volumeLimasPersegi(sisi, tinggi);
                    System.out.println("Nilai Volume Limas Persegi : " + volumeLimas);
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid");
                    break;
            }
        } while (!stop);
        sc.close();

    }

    static void Menu() {
        System.out.println("======= Menu Perhitungan =======");
        System.out.println("1. Hitung Luas Persegi");
        System.out.println("2. Hitung Volume Kubus");
        System.out.println("3. Hitung Luas Permukaan Kubus");
        System.out.println("4. Hitung Volume Limas Persegi");
        System.out.println("0. BERHENTI");
    }

    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        int luas = luasPersegi(s);
        return (luas * t) / 3.0;
    }
}
