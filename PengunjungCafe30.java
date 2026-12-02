package jobsheet11;

public class PengunjungCafe30 {
    public static void main(String[] args) {
        daftarPengunjung(1, "Andi");
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        int total = hitungTotalBelanja(10000,3000,20000);
        System.out.println("Total belanja : Rp" + total);
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String pengunjung : namaPengunjung) {
            System.out.println(nomorMeja + " - " + pengunjung);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
}
