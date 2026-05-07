public class Main {
    public static void main(String[] args) {

        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", 85000, 10);

        Pelanggan pelanggan1 = new Pelanggan("Ria", "Cikampek");

        Admin admin1 = new Admin("Budi");

        buku1.tampilBuku();

        pelanggan1.beliBuku();

        admin1.kelolaBuku();

        Transaksi trx1 = new Transaksi(buku1, 2);

        trx1.hitungTotal();
        trx1.cetakStruk();
    }
}