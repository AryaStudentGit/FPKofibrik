package kofibrikkafe;

public class cproduk {
    private String nama;
    private int harga;
    private int stok;

    public cproduk(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public void setstok(int stok) {
        this.stok = stok;
    }

    public void setstock(int st) {
        this.stok = st;
    }

    public String getnama() {
        return nama;
    }

    public int getharga() {
        return harga;
    }

    public int getstok() {
        return stok;
    }

    public String ToString() {
        return "Nama: " + nama + ", Harga: " + harga + ", Stok: " + stok;
    }
}
