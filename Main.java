import java.util.ArrayList; //Library untuk mendefinisikan ArrayList
import java.util.Scanner;

public class Main {
    //Menggunakan ArrayList (bisa tambah/hapus otomatis), bukan Array kaku [8] lagi
    static ArrayList<Menu> daftarMenu = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiMenu();
        
        //Loop Menu Utama untuk Navigasi Parent (Pilihan Pelanggan dan Admin)
        while (true) {
            System.out.println("\n=== APLIKASI RESTORAN ===");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pemilik/Admin (Pengelolaan)");
            System.out.println("3. Keluar Aplikasi");
            System.out.print("Pilih menu utama (1-3): ");
            String pilihan = input.nextLine();

            if (pilihan.equals("1")) {
                tampilkanMenu();
                prosesPesanan();
            } else if (pilihan.equals("2")) {
                menuAdmin(); //Mengarah ke halaman kelola admin
            } else if (pilihan.equals("3")) {
                System.out.println("Terima kasih telah menggunakan aplikasi ini!");
                break;
            } else {
                System.out.println("Pilihan tidak valid! Silakan pilih 1, 2, atau 3.");
            }
        }
    }

    // Mengisi data awal menggunakan .add() milik ArrayList
    public static void inisialisasiMenu() {
        daftarMenu.add(new Menu("Nasi Padang", 25000, "Makanan"));
        daftarMenu.add(new Menu("Ayam Bakar", 30000, "Makanan"));
        daftarMenu.add(new Menu("Sate Ayam", 20000, "Makanan"));
        daftarMenu.add(new Menu("Gado-Gado", 15000, "Makanan"));
        daftarMenu.add(new Menu("Es Teh Manis", 5000, "Minuman"));
        daftarMenu.add(new Menu("Jus Alpukat", 15000, "Minuman"));
        daftarMenu.add(new Menu("Kopi Hitam", 10000, "Minuman"));
        daftarMenu.add(new Menu("Es Jeruk", 7000, "Minuman"));
    }

    //Penomoran makanan & minuman dipisah agar urutan menu baru selalu runtut (1, 2, 3...)
    public static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        
        // 1. Tampilkan Kategori Makanan
        System.out.println("[ MAKANAN ]");
        int noMakanan = 1; 
        for (Menu m : daftarMenu) {
            if (m.kategori.equalsIgnoreCase("Makanan")) {
                System.out.println(noMakanan + ". " + m.nama + " - Rp " + m.harga);
                noMakanan++; 
            }
        }
        
        // 2. Tampilkan Kategori Minuman
        System.out.println("\n[ MINUMAN ]");
        int noMinuman = 1; 
        for (Menu m : daftarMenu) {
            if (m.kategori.equalsIgnoreCase("Minuman")) {
                System.out.println(noMinuman + ". " + m.nama + " - Rp " + m.harga);
                noMinuman++; 
            }
        }
        System.out.println("----------------------------");
    }

    // Menggunakan perulangan dinamis tanpa batas sampai user ketik 'selesai'
    public static void prosesPesanan() {
        int totalHargaAwal = 0;
        String strukDetails = "";

        System.out.println("Masukkan pesanan (Format: Nama Menu = Jumlah)");
        System.out.println("Ketik 'selesai' jika sudah selesai memesan.\n");

        while (true) { // Loop terus-menerus
            System.out.print("Input Pesanan: ");
            String line = input.nextLine().trim();

            //Tombol keluar pembatasan input jika ketik 'selesai'
            if (line.equalsIgnoreCase("selesai")) {
                break; 
            }

            // Validasi format penulisan
            if (!line.contains(" = ")) {
                System.out.println("Format salah! Gunakan: Nama Menu = Jumlah (Contoh: Nasi Padang = 2)");
                continue;
            }

            String[] parts = line.split(" = ");
            if (parts.length < 2) {
                System.out.println("Format salah! Jumlah pesanan tidak ditemukan.");
                continue;
            }

            String namaInput = parts[0].trim();
            int qty = 0;
            
            // Validasi angka
            try {
                qty = Integer.parseInt(parts[1].trim());
                if (qty <= 0) {
                    System.out.println("Jumlah pesanan harus lebih dari 0!");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Jumlah pesanan harus berupa angka!");
                continue;
            }

            //Pencarian menggunakan For-Each Loop ke ArrayList & Validasi Menu Terdaftar
            Menu menuDitemukan = null;
            for (Menu m : daftarMenu) {
                if (m.nama.equalsIgnoreCase(namaInput)) {
                    menuDitemukan = m;
                    break;
                }
            }

            //Proteksi jika menu salah ketik, sistem menolak dan langsung minta input ulang
            if (menuDitemukan == null) {
                System.out.println("Menu '" + namaInput + "' tidak terdaftar! Sistem meminta input kembali.");
                continue; 
            }

            int subTotal = menuDitemukan.harga * qty;
            totalHargaAwal += subTotal;
            strukDetails += String.format("%-15s x%-2d @ %-7d = Rp %d\n", menuDitemukan.nama, qty, menuDitemukan.harga, subTotal);
        }

        if (totalHargaAwal > 0) {
            cetakStruk(totalHargaAwal, strukDetails);
        } else {
            System.out.println("Tidak ada pesanan yang diproses.");
        }
    }

    // Menghitung komponen biaya dan mencetak hasil akhir (Struk)
    public static void cetakStruk(int totalAwal, String details) {
        int pajak = (int) (totalAwal * 0.10);
        int pelayanan = 20000;
        int diskon = 0;
        String infoPromo = "";

        if (totalAwal > 100000) {
            diskon = (int) (totalAwal * 0.10);
        }

        if (totalAwal > 50000) {
            infoPromo = "Promo: Beli 1 Gratis 1 Minuman (Telah Aktif)\n";
        }

        int totalAkhir = totalAwal + pajak + pelayanan - diskon;

        System.out.println("\n========= STRUK PEMBAYARAN =========");
        System.out.print(details);
        System.out.println("------------------------------------");
        System.out.println("Total Harga Menu  : Rp " + totalAwal);
        System.out.println("Pajak (10%)       : Rp " + pajak);
        System.out.println("Biaya Pelayanan   : Rp " + pelayanan);
        
        if (diskon > 0) {
            System.out.println("Diskon (10%)      : -Rp " + diskon);
        }
        if (!infoPromo.isEmpty()) {
            System.out.println(infoPromo);
        }
        System.out.println("TOTAL BAYAR       : Rp " + totalAkhir);
        System.out.println("====================================");
    }

    //Fitur Kelola Menu Pemilik/Admin (Tambah, Ubah Harga, Hapus + Konfirmasi Ya/Tidak)
    public static void menuAdmin() {
        while (true) {
            System.out.println("\n=== MANAJEMEN MENU APLIKASI (ADMIN) ===");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu Restoran");
            System.out.println("4. Kembali ke Menu Utama (Parent)");
            System.out.print("Pilih aksi (1-4): ");
            String aksi = input.nextLine();

            if (aksi.equals("1")) {
                // Proses Tambah Menu
                System.out.print("Masukkan nama menu baru: ");
                String nama = input.nextLine().trim();
                System.out.print("Masukkan harga menu: ");
                int hargaBaru = Integer.parseInt(input.nextLine().trim());
                System.out.print("Masukkan kategori (Makanan/Minuman): ");
                String kat = input.nextLine().trim();

                daftarMenu.add(new Menu(nama, hargaBaru, kat)); // Otomatis masuk ke baris list
                System.out.println("Menu baru '" + nama + "' berhasil ditambahkan!");

            } else if (aksi.equals("2")) {
                // Proses Ubah Harga Menu
                tampilkanMenuSemuaDenganIndeks();
                System.out.print("Masukkan nomor urut menu yang ingin diubah harganya: ");
                int idx = Integer.parseInt(input.nextLine().trim()) - 1;

                if (idx >= 0 && idx < daftarMenu.size()) {
                    System.out.print("Masukkan harga baru untuk " + daftarMenu.get(idx).nama + ": ");
                    int hg = Integer.parseInt(input.nextLine().trim());

                    // Konfirmasi 'Ya' atau 'Tidak' sesuai instruksi soal poin 5
                    System.out.print("Apakah anda yakin ingin mengubah harga? (Ya/Tidak): ");
                    if (input.nextLine().trim().equalsIgnoreCase("Ya")) {
                        daftarMenu.get(idx).harga = hg;
                        System.out.println("Harga berhasil diperbarui!");
                    } else {
                        System.out.println("Perubahan dibatalkan.");
                    }
                } else {
                    System.out.println("Nomor menu tidak valid!");
                }

            } else if (aksi.equals("3")) {
                // Proses Hapus Menu Restoran
                tampilkanMenuSemuaDenganIndeks();
                System.out.print("Masukkan nomor urut menu yang ingin dihapus: ");
                int idx = Integer.parseInt(input.nextLine().trim()) - 1;

                if (idx >= 0 && idx < daftarMenu.size()) {
                    // Konfirmasi sebelum mengeksekusi hapus data
                    System.out.print("Apakah anda yakin ingin menghapus " + daftarMenu.get(idx).nama + "? (Ya/Tidak): ");
                    if (input.nextLine().trim().equalsIgnoreCase("Ya")) {
                        System.out.println("Menu '" + daftarMenu.get(idx).nama + "' berhasil dihapus.");
                        daftarMenu.remove(idx); // Menghapus data dari list
                    } else {
                        System.out.println("Penghapusan dibatalkan.");
                    }
                } else {
                    System.out.println("Nomor menu tidak valid!");
                }

            } else if (aksi.equals("4")) {
                break; // Keluar dari loop admin, kembali ke parent menu utama
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    //Menampilkan list database lengkap berdasarkan urutan indeks asli ArrayList (Khusus Admin)
    public static void tampilkanMenuSemuaDenganIndeks() {
        System.out.println("\n--- DAFTAR INDEKS MENU RESTORAN ---");
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            System.out.println((i + 1) + ". [" + m.kategori + "] " + m.nama + " - Rp " + m.harga);
        }
    }
}