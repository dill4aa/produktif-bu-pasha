public class Apartemen extends Bangunan {
        String name;
    int rating;
    double sewa;
    int unit;

    public Apartemen() {
        super("Apartemen Biasa", "Tuban", 10);
        this.name = "apartemen murah";
        this.rating = 5;
        this.sewa = 2500000;
        this.unit = 100;
    }

    public Apartemen(String namaBangunan, String alamat, int tinggi, String name, int rating, double sewa, int unit) {
        super(namaBangunan, alamat, tinggi);
        this.name = name;
        this.rating = rating;
        this.sewa = sewa;
        this.unit = unit;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Nama Apartemen : " + name);
        System.out.println("Rating          : " + rating);
        System.out.println("Sewa            : Rp " + sewa);
        System.out.println("Jumlah Unit     : " + unit);
    }
}
