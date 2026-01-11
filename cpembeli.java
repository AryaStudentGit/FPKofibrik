package kofibrikkafe;

class cpembeli {
    
    private String nama;
    private String alamat;

    public cpembeli(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }
    cpembeli (String n){
    nama=n;
    System.out.println(nama+"dibuat...");
}

    public void setAlamat(String a) {
        this.alamat = a;
    }

    
    public String getnama() {
        return nama;
    }

    public String getalamat() {
        return alamat;
    }
}


