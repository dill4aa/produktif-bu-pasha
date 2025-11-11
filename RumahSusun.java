public class RumahSusun extends Apartemen {
     double sewaTahunan;
    String jumlahKamar;

    public RumahSusun() {
        super("Rumah Susun Syariah", "Kediri", 8, "Griya", 4, 1500000, 80);
        this.sewaTahunan = 12000000;
        this.jumlahKamar = "100 kamar";
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Sewa Tahunan   : Rp " + sewaTahunan);
        System.out.println("Jumlah Kamar   : " + jumlahKamar);
    }
}
