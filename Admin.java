class Admin {
    String namaAdmin;

    Admin(String namaAdmin) {
        this.namaAdmin = namaAdmin;
    }

    void kelolaBuku() {
        System.out.println("Admin " + namaAdmin + " mengelola data buku");
    }
}