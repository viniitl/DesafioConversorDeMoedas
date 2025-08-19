public enum Moeda {
    USD("U$"), BRL("R$"), ARS("AR$"), COP("COP$");

    private final String simbolo;

    Moeda(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}

