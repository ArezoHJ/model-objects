public class Hiss {
    private int vaning = 1;
    private final int antalVaningar;
    private boolean dorrOpp = false;

    public Hiss(int antalVaningar) {
        if (antalVaningar < 1) {
            throw new IllegalArgumentException("Hissen måste ha minst en våning.");
        }
        this.antalVaningar = antalVaningar;
    }

    public void oppnaDorr() {
        dorrOpp = true;
    }

    public void stangDorr() {
        dorrOpp = false;
    }

    public void akTillVaning(int malVaning) {
        if (malVaning < 1 || malVaning > antalVaningar) {
            throw new IllegalArgumentException("Våningen finns inte i byggnaden.");
        }
        if (dorrOpp) {
            throw new IllegalStateException("Stäng hissdörren innan hissen åker.");
        }
        vaning = malVaning;
    }

    @Override
    public String toString() {
        return "Hiss på våning " + vaning + " av " + antalVaningar;
    }
}
