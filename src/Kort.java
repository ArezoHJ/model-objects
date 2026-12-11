public class Kort {
    private final Farg farg;
    private final Valor valor;

    public Kort(Farg farg, Valor valor) {
        if (farg == null || valor == null) {
            throw new IllegalArgumentException("Kortet måste ha både färg och valör.");
        }
        this.farg = farg;
        this.valor = valor;
    }

    public Farg getFarg() {
        return farg;
    }

    public Valor getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return valor + " i " + farg;
    }
}
