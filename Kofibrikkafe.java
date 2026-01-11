package kofibrikkafe;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kofibrikkafe {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "atmin";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Username: ");
        String inputUsername = sc.nextLine();
        System.out.print("Password: ");
        String inputPassword = sc.nextLine();

        if (login(inputUsername, inputPassword)) {
            // Login berhasil, jalankan aplikasi
            runApplication(sc);
        } else {
            System.out.println("Username atau password salah.");
        }
    }

    private static boolean login(String username, String password) {
        return username.equals(USERNAME) && password.equals(PASSWORD);
    }

    private static void runApplication(Scanner sc) {
        List<cproduk> produk = new ArrayList<>();
        List<cpembeli> pembeli = new ArrayList<>();
        ctransaksi tr = null;

        //maem
        produk.add(new cproduk("Nasi Putih", 4000, 10));
        produk.add(new cproduk("Telor", 5000, 10));
        produk.add(new cproduk("Indomie Goreng", 6000, 10));
        produk.add(new cproduk("Sedap Soto", 6000, 10));
        produk.add(new cproduk("Sedap Goreng", 6000, 10));
        produk.add(new cproduk("Sedap Kari Special", 6000, 10));
        produk.add(new cproduk("Sarimie Goreng Duo", 9000, 10));
        produk.add(new cproduk("Nasi Goreng Telor", 15000, 10));
        produk.add(new cproduk("Nasi Geprek Ayam Fillet", 17000, 10));
        produk.add(new cproduk("Nasi Chicken Katsu", 17000, 10));
        produk.add(new cproduk("Nasi Bakso Kepiting", 17000, 10));
        produk.add(new cproduk("Nasi Bakso Kepting Penyet", 17000, 10));

        //snek
        produk.add(new cproduk("Tahu Pong", 9000, 10));
        produk.add(new cproduk("Roti Bakar Choco", 9000, 10));
        produk.add(new cproduk("Roti Bakar Keju", 9000, 10));
        produk.add(new cproduk("Roti Bakar Chocokeju", 11000, 10));
        produk.add(new cproduk("French Fries", 12000, 10));
        produk.add(new cproduk("Nugget Kulit Ayam", 12000, 10));
        produk.add(new cproduk("Samosa", 13000, 10));
        produk.add(new cproduk("Singkong Keju", 12000, 10));
        produk.add(new cproduk("Tahu Bakso", 12000, 10));
        produk.add(new cproduk("Maryam Choco", 12000, 10));
        produk.add(new cproduk("Maryam Keju", 12000, 10));
        produk.add(new cproduk("Maryam Choco Keju", 12000, 10));
        produk.add(new cproduk("Burger (Beef/Chicken)", 15000, 10));
        produk.add(new cproduk("Pizza", 18000, 10));

        //miumn
        produk.add(new cproduk("Avocado Frappe", 11000, 10));
        produk.add(new cproduk("Taro Frappe", 11000, 10));
        produk.add(new cproduk("Choco Frappe", 12000, 10));
        produk.add(new cproduk("Bubblegum Frappe", 11000, 10));
        produk.add(new cproduk("Lychee Mojito", 12000, 10));
        produk.add(new cproduk("Strawberry Mojito", 12000, 10));

        int pilih = 0;
        do {
            System.out.println("\nMENU APP");
            System.out.println("1. Produk");
            System.out.println("2. Transaksi");
            System.out.println("3. Exit");
            System.out.print("Pilihan anda: ");
            pilih = sc.nextInt();
            switch (pilih) {
                case 1:
                    System.out.println("[Produk]");
                    System.out.println("1. Tambah");
                    System.out.println("2. Ubah");
                    System.out.println("3. Hapus");
                    System.out.println("4. Preview");
                    System.out.print("Pilihan anda= ");
                    int pilih2 = sc.nextInt();
                    switch (pilih2) {
                        case 1:
                            sc.nextLine(); // Membersihkan newline
                            System.out.print("Nama= ");
                            String nm = sc.nextLine();
                            System.out.print("Harga= ");
                            int hg = sc.nextInt();
                            System.out.print("Stok= ");
                            int st = sc.nextInt();

                            produk.add(new cproduk(nm, hg, st));
                            break;
                        case 2:
                            System.out.print("Stok baru= ");
                            st = sc.nextInt();
                            System.out.println("Yakin nih mau ganti? ");
                            System.out.println("1. Hooh\n2. Gajadi deh...");
                            int jwb = sc.nextInt();
                            if (jwb == 1) {
                                // Ubah stok produk
                                System.out.println("Pilih produk yang ingin diubah:");
                                for (int i = 0; i < produk.size(); i++) {
                                    System.out.println((i + 1) + ". " + produk.get(i).getnama());
                                }
                                int indexProduk = sc.nextInt() - 1;
                                if (indexProduk >= 0 && indexProduk < produk.size()) {
                                    produk.get(indexProduk).setstock(st);
                                    System.out.println("Stok berhasil diubah");
                                } else {
                                    System.out.println("Produk tidak valid");
                                }
                            } else {
                                System.out.println("Batal");
                            }
                            break;
                        case 3:
                            sc.nextLine(); // Membersihkan newline
                            System.out.print("Nama= ");
                            nm = sc.nextLine();

                            // Hapus produk berdasarkan nama
                            System.out.println("Yakin mau hapus?");
                            System.out.println("1. Ya\n2. Gajadi ah");
                            int jwb1=sc.nextInt();
                            if (jwb1 == 1) {
                                
                            
                            boolean found = false;
                            for (int i = 0; i < produk.size(); i++) {
                                if (nm.equalsIgnoreCase(produk.get(i).getnama())) {
                                    produk.remove(i);
                                    found = true;
                                    System.out.println("Produk berhasil dihapus");
                                    break;
                                }
                            }
                            if (!found) {
                                System.out.println("Produk tidak ditemukan");
                            }
                            }else {
                                System.out.println("Batal");
                            }
                            break;
                        case 4:
                            // Menampilkan preview produk
                            System.out.println("Preview Produk:");
                            for (int i = 0; i < produk.size(); i++) {
                                System.out.println((i + 1) + ". " + produk.get(i).ToString());
                            }
                            break;
                    }
                    break;
                case 2:
                    System.out.println("TRANSAKSI");
                    System.out.println("1. Tambah\n2. Ubah");
                    System.out.println("3. Hapus\n4. Cetak");
                    System.out.println("5. Bayar");
                    System.out.print("Pilih: ");
                    int pilih3 = sc.nextInt();
                    switch (pilih3) {
                        case 1:
                        sc.nextLine(); // Membersihkan newline
                        System.out.print("Nama Pembeli = ");
                        String n = sc.nextLine();
                        System.out.print("Alamat Pembeli = ");
                        String a = sc.nextLine();
                        cpembeli pembeliBaru = new cpembeli(n, a);
                        pembeli.add(pembeliBaru); // Menambahkan pembeli ke daftar pembeli

                        tr = new ctransaksi();
                        tr.setpembeli(pembeliBaru); // Mengatur pembeli transaksi dengan pembeliBaru

                        String pr;
                        int j;
                        do {
                            System.out.println("Menu Makanan:");
                            for (int i = 0; i < produk.size(); i++) {
                                System.out.println((i + 1) + ". " + produk.get(i).getnama() + " (" + produk.get(i).getharga() + ")");
                            }
                            System.out.println("0. Selesai");
                            System.out.print("Pilih Menu = ");
                            int menuPilih = sc.nextInt();
                            if (menuPilih == 0) {
                                break;
                            } else if (menuPilih > 0 && menuPilih <= produk.size()) {
                                System.out.print("Jumlah = ");
                                j = sc.nextInt();
                                tr.tambahproduk(produk.get(menuPilih - 1), j);
                                System.out.println("Tambah Sukses");
                            } else {
                                System.out.println("Menu tidak valid");
                            }
                        } while (true);
                        break;
                        case 2:
                            // Ubah jumlah produk dalam transaksi
                            System.out.println("Yakin mau hapus?");
                            System.out.println("1. Ya\n2. Gajadi ah");
                            int jwb2 =sc.nextInt();
                            if (jwb2 == 1) {
                            if (tr != null) {
                                System.out.println("Keranjang saat ini:");
                                tr.lihattransaksi();
                                System.out.print("Nama Produk yang ingin diubah jumlahnya = ");
                                sc.nextLine(); // Membersihkan newline
                                String namaProduk = sc.nextLine();
                                System.out.print("Jumlah baru = ");
                                int newJumlah = sc.nextInt();
                                tr.ubahJumlahProduk(namaProduk, newJumlah);
                            } else {
                                System.out.println("Keranjang Kosong!");
                            }
                            break;
                            }else{
                                System.out.println("Batal");
                            }
                        case 3:
                            // Hapus produk dari transaksi
                                System.out.println("Yakin mau hapus?");
                            System.out.println("1. Ya\n2. Gajadi ah");
                            int jwb3 =sc.nextInt();
                                if (jwb3 == 1) {
                            if (tr != null) {
                                System.out.println("Keranjang saat ini:");
                                tr.lihattransaksi();
                                System.out.print("Nama Produk yang ingin dihapus = ");
                                sc.nextLine(); // Membersihkan newline
                                String namaProduk = sc.nextLine();
                                tr.hapusProduk(namaProduk);
                            } else {
                                System.out.println("Keranjang Kosong!");
                            }
                            break;
                                }else{
                                    System.out.println("Batal");
                                }
                        case 4:
                            // Cetak transaksi
                            if (tr != null) {
                                System.out.println("Pembeli : " + tr.getpembeli().getnama());
                                System.out.println("Alamat: " + tr.getpembeli().getalamat());
                                tr.lihattransaksi();
                                int totalHarga = tr.totalharga(); // Hitung total harga transaksi
                                System.out.println("Total Harga: " + totalHarga);
                            } else {
                                System.out.println("Keranjang Kosong!");
                            }
                            break;
                    case 5:
                    // Pembayaran
                    if (tr != null) {
                        System.out.println("Keranjang saat ini:");
                        tr.lihattransaksi();

                        // Hitung total harga transaksi
                        int totalHarga = tr.totalharga();
                        System.out.println("Total Harga: " + totalHarga);

                        // Input uang pembayaran
                        System.out.print("Masukkan uang pembayaran: ");
                        int uangPembayaran = sc.nextInt();

                        // Hitung kembalian
                        int kembalian = uangPembayaran - totalHarga;
                        if (kembalian < 0) {
                            System.out.println("Uang pembayaran kurang!");
                        } else {
                            System.out.println("Uang Kembali: " + kembalian);
                            // Bersihkan transaksi setelah pembayaran selesai
                            tr = null;
                            System.out.println("Transaksi selesai!");
                        }
                    } else {
                        System.out.println("Keranjang Kosong!");
                    }
                    break;

                    }
                    
                    break;
                case 3:
                    System.out.println("Terima Kasih..");
                            
                    break;
            }
        } while (pilih != 3);
    }
}
