package jobsheet11;

public class Kafe30 {
    public static void main(String[] args) {
        Menu("Budi", false);
    }

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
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
}
