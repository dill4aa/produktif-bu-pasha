public class DriverClass {
     public static void main(String[] args) {
        System.out.println("====== DATA BANGUNAN ======");
        Bangunan b = new Bangunan();
        b.print();

        System.out.println("\n====== DATA SEKOLAH ======");
        Sekolah s = new Sekolah();
        s.display();

        System.out.println("\n====== DATA APARTEMEN ======");
        Apartemen a = new Apartemen();
        a.print();

        System.out.println("\n====== DATA RUMAH SUSUN ======");
        RumahSusun r = new RumahSusun();
        r.print();

        System.out.println("\n====== DATA KONDOMINIUM ======");
        Kondominium k = new Kondominium();
        k.print();
}
}