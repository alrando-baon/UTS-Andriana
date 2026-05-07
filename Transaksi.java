class Transaksi {
    Buku buku;
    int jumlah;
    int total;

    Transaksi(Buku buku, int jumlah) {
        this.buku = buku;
        this.jumlah = jumlah;
    }

    void hitungTotal() {
        total = buku.harga * jumlah;
    }

    void cetakStruk() {
        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Judul  : " + buku.judul);
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Total  : " + total);
    }
}