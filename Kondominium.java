public class Kondominium extends Apartemen {
     double harga;
    int jumlahUnit;
    double setSewa;

    public Kondominium() {
        super("Kondominium Elit", "PIK 2", 20, "Elit Residence", 5, 5000000, 50);
        this.harga = 2000000000;
        this.jumlahUnit = 50;
        this.setSewa = 3000000;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Harga          : Rp " + harga);
        System.out.println("Jumlah Unit    : " + jumlahUnit);
        System.out.println("Set Sewa       : Rp " + setSewa);
    }
}
