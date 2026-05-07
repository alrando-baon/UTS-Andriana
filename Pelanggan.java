class Pelanggan {
    String nama;
    String alamat;

    Pelanggan(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    void beliBuku() {
        System.out.println(nama + " membeli buku");
    }
}