import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static RentalSystem sistem = new RentalSystem();

    public static void main(String[] args) throws SewaException {
        preloadData();

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1 -> tambahKendaraan();
                case 2 -> sistem.tampilkanDaftarKendaraan();
                case 3 -> menuSewa();
                case 4 -> menuKembalikan();
                case 5 -> System.out.println("Terima kasih telah menggunakan Go Drive!");
                default -> System.out.println("[ERROR] Pilihan tidak valid.");
            }
        } while (pilihan != 5);
    }

    static void tampilkanMenu() {
        System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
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
        String kode = sc.nextLine().trim();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = sc.nextLine().trim();

        System.out.print("Masukkan harga sewa per hari: ");
        double harga = sc.nextDouble();
        sc.nextLine();

        if (jenis.equals("mobil")) {
            System.out.print("Masukkan kapasitas kursi: ");
            int kursi = sc.nextInt();
            sc.nextLine();
            Kendaraan mobil = new Mobil(kode, nama, harga, kursi);
            sistem.tambahKendaraan(mobil);

        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = sc.nextLine().trim();
            Kendaraan motor = new Motor(kode, nama, harga, transmisi);
            sistem.tambahKendaraan(motor);

        } else {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Masukkan 'mobil' atau 'motor'.");
        }
    }

    static void menuSewa() throws SewaException {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = sc.nextLine().trim();

        System.out.print("Masukkan durasi sewa (dalam hari): ");
        int lama = sc.nextInt();
        sc.nextLine();

        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = sc.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        sistem.sewaKendaraan(kode, lama, isVIP);
    }

    static void menuKembalikan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = sc.nextLine().trim();
        sistem.kembalikanKendaraan(kode);
    }

    static void preloadData() {
        sistem.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        sistem.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        sistem.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        sistem.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        sistem.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        sistem.tambahKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));
    }
}