public class Buku {
    private String judul;
    private String penulis;
    private int tahunTerbit;
    private int jumlahHalaman;
    private String namaPenerbit;

    public Buku(String judul, String penulis, int tahunTerbit, int jumlahHalaman, String namaPenerbit) {
        if (tahunTerbit <= 0) {
            throw new IllegalArgumentException("Tahun terbit tidak valid");
        }
        if (jumlahHalaman <= 0) {
            throw new IllegalArgumentException("Jumlah halaman tidak valid");
        }
        if (judul == null || judul.isEmpty()) {
            throw new IllegalArgumentException("Judul tidak boleh kosong");
        }
        if (penulis == null || penulis.isEmpty()) {
            throw new IllegalArgumentException("Penulis tidak boleh kosong");
        }
        if (namaPenerbit == null || namaPenerbit.isEmpty()) {
            throw new IllegalArgumentException("Nama penerbit tidak boleh kosong");
        }

        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
        this.jumlahHalaman = jumlahHalaman;
        this.namaPenerbit = namaPenerbit;
    }

    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getTahunTerbit() { return tahunTerbit; }
    public int getJumlahHalaman() { return jumlahHalaman; }
    public String getNamaPenerbit() { return namaPenerbit; }

    public void setJudul(String judul) {
        if (judul == null || judul.isEmpty()) {
            throw new IllegalArgumentException("Judul tidak boleh kosong");
        }
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        if (penulis == null || penulis.isEmpty()) {
            throw new IllegalArgumentException("Penulis tidak boleh kosong");
        }
        this.penulis = penulis;
    }

    public void setTahunTerbit(int tahunTerbit) {
        if (tahunTerbit <= 0) {
            throw new IllegalArgumentException("Tahun terbit tidak valid");
        }
        this.tahunTerbit = tahunTerbit;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        if (jumlahHalaman <= 0) {
            throw new IllegalArgumentException("Jumlah halaman tidak valid");
        }
        this.jumlahHalaman = jumlahHalaman;
    }

    public void setNamaPenerbit(String namaPenerbit) {
        if (namaPenerbit == null || namaPenerbit.isEmpty()) {
            throw new IllegalArgumentException("Nama penerbit tidak boleh kosong");
        }
        this.namaPenerbit = namaPenerbit;
    }

    public void displayInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("Nama Penerbit: " + namaPenerbit);
    }
}
