package kofibrikkafe;
import java.util.ArrayList;
import java.util.List;

public class ctransaksi {
    private cpembeli pbl;
    private cproduk[] prd;
    private int idxprd; // indeksarray
    private int maksprd; // makskapasitasarray
    private int[] jumprd;
    private int[] totprd;
    private String kode;
    private String tgl;
    private int total;
    private int jumlah;
    private cpembeli pembeli;
    private List<cproduk> daftarproduk = new ArrayList<>();
    private List<Integer> jumlahproduk = new ArrayList<>();

    public ctransaksi() {
        prd = new cproduk[5];
        jumprd = new int[5];
        totprd = new int[5];
        idxprd = 0;
        maksprd = 5;
        System.out.println("Default constructor transaksi...");
    }

    public void setpembeli(String n, String a) {
        pbl = new cpembeli(n, a);
    }

    public void setpembeli(cpembeli pb) {
        pbl = pb;
    }

    public void setproduk(cproduk p) {
        prd[idxprd] = p;
        idxprd++;
    }

    public void setjumlah(int j) {
        jumlah = j;
    }

    public void settotal(int t) {
        total = t;
    }

    public cpembeli getpembeli() {
        return pbl;
    }

    public cproduk[] getproduk() {
        return prd;
    }

    public int getjumlah() {
        return jumlah;
    }

    public int gettotal() {
        return total;
    }

    public int getidxprd() {
        return idxprd;
    }
    
    public int totalharga() {
        int total = 0;
        for (int i = 0; i < daftarproduk.size(); i++) {
        cproduk produk = daftarproduk.get(i);
        int jumlah = jumlahproduk.get(i);
        total += produk.getharga() * jumlah;
        }
        return total;
    }

    public void tambahproduk(cproduk p, int j) {
        if (idxprd < maksprd) {
            prd[idxprd] = p;
            jumprd[idxprd] = j;
            totprd[idxprd] = j * p.getharga();
            idxprd++;
            daftarproduk.add(p);
            jumlahproduk.add(j);
        } else {
            System.out.println("Keranjang Penuh!");
        }
    }

    public void lihattransaksi() {
        System.out.println("Daftar Belanja");
        for (int i = 0; i < idxprd; i++) {
            System.out.println((i + 1) + ". " + prd[i].getnama()+ "(" + jumprd[i]+ ")");
        }
        System.out.println("");
    }

    public void hapusproduk(cproduk p) {
        int index = -1;
        for (int i = 0; i < idxprd; i++) {
            if (prd[i].getnama().equalsIgnoreCase(p.getnama())) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = index; i < idxprd - 1; i++) {
                prd[i] = prd[i + 1];
                jumprd[i] = jumprd[i + 1];
                totprd[i] = totprd[i + 1];
            }
            prd[idxprd - 1] = null;
            jumprd[idxprd - 1] = 0;
            totprd[idxprd - 1] = 0;
            idxprd--;
            System.out.println("Produk berhasil dihapus dari keranjang.");
        } else {
            System.out.println("Produk tidak ditemukan dalam keranjang.");
        }
    }

    public void ubahJumlahProduk(String namaProduk, int newJumlah) {
        for (int i = 0; i < idxprd; i++) {
            if (prd[i].getnama().equalsIgnoreCase(namaProduk)) {
                jumprd[i] = newJumlah;
                totprd[i] = newJumlah * prd[i].getharga();
                System.out.println("Jumlah produk '" + namaProduk + "' berhasil diubah menjadi " + newJumlah);
                return;
            }
        }
        System.out.println("Produk tidak ditemukan dalam keranjang.");
    }

    public void hapusProduk(String namaProduk) {
        int index = -1;
        for (int i = 0; i < idxprd; i++) {
            if (prd[i].getnama().equalsIgnoreCase(namaProduk)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            for (int i = index; i < idxprd - 1; i++) {
                prd[i] = prd[i + 1];
                jumprd[i] = jumprd[i + 1];
                totprd[i] = totprd[i + 1];
            }
            prd[idxprd - 1] = null;
            jumprd[idxprd - 1] = 0;
            totprd[idxprd - 1] = 0;
            idxprd--;
            System.out.println("Produk '" + namaProduk + "' berhasil dihapus dari keranjang.");
        } else {
            System.out.println("Produk tidak ditemukan dalam keranjang.");
        }
    }


}
