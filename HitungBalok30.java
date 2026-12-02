package jobsheet11;

import java.util.Scanner;

public class HitungBalok30 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol,lp;
        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();
        L = hitungLuas(p, l);
        lp = hitungLuasPermukaanBalok(p, l, t);

        System.out.println("Luas permukaan balok adalah " + lp);
        System.out.println("Luas persegi panjang adalah " + L);
        vol = hitungVolume(t, p, l);

        System.out.println("Volume balok adalah " + vol);
        input.close();
    }

    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }
}
