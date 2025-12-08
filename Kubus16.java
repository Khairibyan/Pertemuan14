public class Kubus16 {

    static int hitungVolume(int sisi) {
        return sisi * sisi * sisi;
    }

    static int hitungLuasPermukaan(int sisi) {
        return 6 * sisi * sisi;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        int s = sc.nextInt();

        int volume = hitungVolume(s);
        int luasPermukaan = hitungLuasPermukaan(s);

        System.out.println("Volume Kubus = " + volume);
        System.out.println("Luas Permukaan Kubus = " + luasPermukaan);

        sc.close();
    }
}
