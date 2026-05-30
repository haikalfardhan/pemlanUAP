    import java.util.ArrayList;

    public class GoDriveRentalMobilMotor {
        // Menggunakan ArrayList (Collection) untuk menyimpan data armada
        private ArrayList<Kendaraan> daftarKendaraan;

        public GoDriveRentalMobilMotor() {
            daftarKendaraan = new ArrayList<>();
        }

        public void tambahKendaraan(Kendaraan k) {
            daftarKendaraan.add(k);
            System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
        }

        public void tampilkanDaftarKendaraan() {
            System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
            if (daftarKendaraan.isEmpty()) {
                System.out.println("Belum ada kendaraan yang terdaftar.");
                return;
            }
            
            for (int i = 0; i < daftarKendaraan.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarKendaraan.get(i).tampilInfo(); 
            }
        }

        public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP) throws KendaraanTidakTersediaException {
            Kendaraan kendaraanSewa = null;
            
            // Cek apakah kode kendaraan valid dan ada di list
            for (Kendaraan k : daftarKendaraan) {
                if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                    kendaraanSewa = k;
                    break;
                }
            }

            // Trigger Exception jika kendaraan tidak ketemu atau lagi disewa orang
            if (kendaraanSewa == null || !kendaraanSewa.isTersedia()) {
                throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + 
                    " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
            }

            // Update status kendaraan menjadi tidak tersedia
            kendaraanSewa.setTersedia(false);
            
            // --- Kalkulasi Biaya ---
            double biayaDasarHarian = kendaraanSewa.getHargaSewaPerHari() * lamaSewa;
            double totalBiayaKotor = kendaraanSewa.hitungBiayaDasar(lamaSewa); 
            double biayaTambahan = totalBiayaKotor - biayaDasarHarian;
            double diskon = 0;

            // Cek fitur opsional (Diskon VIP 10% dan Sewa > 7 hari 5%)
            if (isVIP) diskon += (totalBiayaKotor * 0.10);
            if (lamaSewa > 7) diskon += (totalBiayaKotor * 0.05);

            double totalAkhir = totalBiayaKotor - diskon;

            // --- Cetak Struk ---
            System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
            System.out.println("Kendaraan Berhasil Disewa!");
            System.out.println("Unit\t\t: " + kendaraanSewa.getNamaKendaraan() + " (" + kendaraanSewa.getKodeKendaraan() + ")");
            System.out.println("Lama Sewa\t: " + lamaSewa + " hari");
            System.out.printf("Biaya Dasar Harian : Rp %,.0f\n", biayaDasarHarian);
            
            // Menampilkan rincian biaya tambahan secara spesifik
            if (biayaTambahan > 0) {
                if (kendaraanSewa instanceof Mobil) {
                    System.out.printf("Tambahan Kursi (>5): Rp %,.0f\n", biayaTambahan);
                } else if (kendaraanSewa instanceof Motor) {
                    System.out.printf("Biaya Asuransi (Matik): Rp %,.0f\n", biayaTambahan);
                }
            }

            if (isVIP) System.out.printf("Diskon Member VIP (10%%): -Rp %,.0f\n", (totalBiayaKotor * 0.10));
            if (lamaSewa > 7) System.out.printf("Diskon Sewa Lama (5%%): -Rp %,.0f\n", (totalBiayaKotor * 0.05));
            
            System.out.println("------------------------------");
            System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f\n", totalAkhir);
        }

        public void kembalikanKendaraan(String kode) {
            for (Kendaraan k : daftarKendaraan) {
                if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                    if (!k.isTersedia()) {
                        k.setTersedia(true); // Ubah status kembali tersedia
                        System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ") berhasil dikembalikan. Status: Tersedia.");
                    } else {
                        System.out.println("[INFO] Kendaraan dengan kode " + kode + " sudah berada di garasi (belum disewa).");
                    }
                    return;
                }
            }
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan!");
        }
    }