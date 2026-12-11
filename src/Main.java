public class Main {
    public static void main(String[] args) {
        Hiss hiss = new Hiss(10);
        hiss.oppnaDorr();
        hiss.stangDorr();
        hiss.akTillVaning(4);
        System.out.println(hiss);

        Kort kort = new Kort(Farg.HJARTER, Valor.ESS);
        System.out.println(kort);

        Produkt produkt = new Produkt("Anteckningsbok", 49.90, 12);
        produkt.salj(2);
        System.out.println(produkt);
    }
}
