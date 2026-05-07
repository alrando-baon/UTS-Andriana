class Buku {
    String judul;
    String penulis;
    int harga;
    int stok;

    Buku(String judul, String penulis, int harga, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
        this.stok = stok;
    }

    void tampilBuku() {
        System.out.println("Judul  : " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Harga  : " + harga);
        System.out.println("Stok   : " + stok);
    }
}