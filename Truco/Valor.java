public enum Valor {
    QUATRO(1), CINCO(2), SEIS(3), SETE(4), DAMA(5), VALETE(6), REI(7), AS(8), DOIS(9), TRES(10),
    SETE_OUROS(11), AS_ESPADAS(12), SETE_COPAS(13), QUATRO_PAUS(14);

    private final int forca;
    Valor(int forca) { this.forca = forca; }
    public int getForca() { return forca; }
}
