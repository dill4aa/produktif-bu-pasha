public class Bangunan {
    String namaBangunan;
    String alamat;
    int tinggi;

    public Bangunan() {
        this.namaBangunan = "gedung";
        this.alamat = "Jombang";
        this.tinggi = 3;
    }

    public Bangunan(String namaBangunan, String alamat, int tinggi) {
        this.namaBangunan = namaBangunan;
        this.alamat = alamat;
        this.tinggi = tinggi;
    }

    public void print() {
        System.out.println("Nama Bangunan : " + namaBangunan);
        System.out.println("Alamat        : " + alamat);
        System.out.println("Tinggi        : " + tinggi + " lantai");
    }
}
