package UAP;

import java.util.Scanner;

public class MainRentalSystem {
    static Scanner sc = new Scanner(System.in);
    static GoDriveRentalSystem system = new GoDriveRentalSystem();

    public static void main(String[] args) {
        int pilihan;
        do {
            tampilMenu();
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1 -> tambahKendaraan();
                case 2 -> system.tampilkanDaftarKendaraan();
                case 3 -> menuSewa();
                case 4 -> menuKembalikan();
                case 5 -> System.out.println("Terima kasih telah menggunakan GoDrive!");
                default -> System.out.println("[ERROR] Pilihan tidak valid.");
            }
            System.out.println();
        } while (pilihan != 5);
    }

    static void tampilMenu() {
        System.out.println("====== MENU GO DRIVE RENTAL SYSTEM ======");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
    }

    static void tambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = sc.nextLine().trim().toLowerCase();

        System.out.print("Masukkan kode kendaraan: ");
        String kode = sc.nextLine().trim().toUpperCase();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = sc.nextLine().trim();

        System.out.print("Masukkan harga sewa per hari: ");
        double harga = sc.nextDouble();
        sc.nextLine();

        if (jenis.equals("mobil")) {
            System.out.print("Masukkan kapasitas kursi: ");
            int kursi = sc.nextInt();
            sc.nextLine();
            Mobil m = new Mobil(kode, nama, harga, kursi);
            system.tambahKendaraan(m);
        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = sc.nextLine().trim();
            Motor m = new Motor(kode, nama, harga, transmisi);
            system.tambahKendaraan(m);
        } else {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Gunakan 'mobil' atau 'motor'.");
        }
    }

    static void menuSewa() {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = sc.nextLine().trim().toUpperCase();

        System.out.print("Masukkan durasi sewa (dalam hari): ");
        int lama = sc.nextInt();
        sc.nextLine();

        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = sc.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        try {
            system.sewaKendaraan(kode, lama, isVIP);
        } catch (KendaraanTidakTersediaException e) {
            throw new RuntimeException(e);
        }
    }

    static void menuKembalikan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = sc.nextLine().trim().toUpperCase();
        system.kembalikanKendaraan(kode);
    }
}
