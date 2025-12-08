import java.util.Scanner;

public class Kafe16 {

    public static void Menu(String namaPelanggan, boolean isMember, String kodePromo) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (kodePromo == "DISKON50") {
            System.out.println("Promo berlaku: Diskon 50%");
        } else if (kodePromo == "DISKON30") {
            System.out.println("Promo berlaku: Diskon 30%");
        } else {
            System.out.println("Kode promo tidak valid");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga16(int pilihanMenu, int banyakItem, String kodePromo) {
        int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;

        if (kodePromo == "DISKON50") {
            System.out.println("Diskon 50% diterapkan");
            hargaTotal = hargaTotal / 2;
        } else if (kodePromo == "DISKON30") {
            System.out.println("Diskon 30% diterapkan");
            hargaTotal = hargaTotal - (hargaTotal * 30 / 100);
        } else {
            System.out.println("Kode promo tidak valid");
        }

        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Budi", true, "DISKON30");

        int totalKeseluruhan = 0;
        char lagi;

        do {
            System.out.print("\nMasukan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            System.out.print("Masukan banyak item: ");
            int banyakItem = sc.nextInt();

            int totalHarga = hitungTotalHarga16(pilihanMenu, banyakItem, "DISKON30");
            totalKeseluruhan += totalHarga;

            System.out.print("Pesan menu lain? (y/n): ");
            lagi = sc.next().charAt(0);

        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("Total harga semua pesanan: Rp " + totalKeseluruhan);
    }
}
