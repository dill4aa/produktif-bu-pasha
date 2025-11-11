public class Sekolah extends Bangunan {
     int jumlahSiswa;
    int jumlahGuru;
    char akreditasi;
    public Sekolah() {
        super("SMAN 1 Jakarta", "Jakarta", 3);
        this.jumlahSiswa = 500;
        this.jumlahGuru = 30;
        this.akreditasi = 'A';
    }
    public void tampilkanData() {
        super.print();
        System.out.println("Jumlah Siswa   : " + jumlahSiswa);
        System.out.println("Jumlah Guru    : " + jumlahGuru);
        System.out.println("Akreditasi     : " + akreditasi);
    }
    public void display() {
        tampilkanData();
    }
}

