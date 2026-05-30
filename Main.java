import java.util.Scanner;

public class Main {
    private static GoDriveRentalMobilMotor rentalMobilMotor = new GoDriveRentalMobilMotor();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws KendaraanTidakTersediaException {
        
        rentalMobilMotor.tambahKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        rentalMobilMotor.tambahKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        rentalMobilMotor.tambahKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        rentalMobilMotor.tambahKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        rentalMobilMotor.tambahKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        rentalMobilMotor.tambahKendaraan(new Mobil("MBL05", "HRV Shand Khaki", 400000, 4));

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("Fardhan Haikal Taufik - 255150707111008");
            System.out.println("\n====== MENU GO DRIVE RENTAL MOBIL MOTOR ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    menuTambahKendaraan();
                    break;
                case 2:
                    rentalMobilMotor.tampilkanDaftarKendaraan();
                    break;
                case 3:
                    menuSewaKendaraan();
                    break;
                case 4:
                    menuKembalikanKendaraan();
                    break;
                case 5:
                    isRunning = false;
                    System.out.println("Terima kasih Sudah Rental!");
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid! Silakan coba lagi.");
            }
        }
        input.close();
    }

    private static void menuTambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = input.nextLine().toLowerCase();
        
        System.out.print("Masukkan kode kendaraan: ");
        String kode = input.nextLine();
        
        System.out.print("Masukkan nama kendaraan: ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan harga sewa per hari: ");
        double harga = input.nextDouble();
        input.nextLine(); 

        if (jenis.equals("mobil")) {
            System.out.print("Masukkan kapasitas kursi: ");
            int kursi = input.nextInt();
            input.nextLine(); 
            rentalMobilMotor.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
            
        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = input.nextLine();
            rentalMobilMotor.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
            
        } else {
            System.out.println("[ERROR] Jenis kendaraan harus 'mobil' atau 'motor'.");
        }
    }

    private static void menuSewaKendaraan() throws KendaraanTidakTersediaException {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = input.nextLine();
        
        System.out.print("Masukkan durasi sewa (dalam hari): ");
        int lamaSewa = input.nextInt();
        input.nextLine(); 
        
        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = input.nextLine();
        boolean isVIP = vipInput.equalsIgnoreCase("y");

        rentalMobilMotor.sewaKendaraan(kode, lamaSewa, isVIP);
    }

    private static void menuKembalikanKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = input.nextLine();
        rentalMobilMotor.kembalikanKendaraan(kode);
    }
}