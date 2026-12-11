public class Produkt {
    private final String namn;
    private final double pris;
    private int lagerAntal;

    public Produkt(String namn, double pris, int lagerAntal) {
        if (namn == null || namn.isBlank()) {
            throw new IllegalArgumentException("Produktens namn får inte vara tomt.");
        }
        if (pris < 0 || !Double.isFinite(pris)) {
            throw new IllegalArgumentException("Priset måste vara ett giltigt, icke-negativt tal.");
        }
        if (lagerAntal < 0) {
            throw new IllegalArgumentException("Lagersaldot får inte vara negativt.");
        }
        this.namn = namn;
        this.pris = pris;
        this.lagerAntal = lagerAntal;
    }

    public void salj(int antal) {
        if (antal < 1) {
            throw new IllegalArgumentException("Antalet måste vara minst ett.");
        }
        if (antal > lagerAntal) {
            throw new IllegalStateException("Det finns inte tillräckligt många i lager.");
        }
        lagerAntal -= antal;
    }

    public void fyllPaLager(int antal) {
        if (antal < 1) {
            throw new IllegalArgumentException("Antalet måste vara minst ett.");
        }
        lagerAntal += antal;
    }

    @Override
    public String toString() {
        return namn + " (" + pris + " kr), " + lagerAntal + " st i lager";
    }
}
