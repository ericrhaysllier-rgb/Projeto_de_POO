import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {
    private List<Carta> cartas;

    public Baralho() {
        this.cartas = new ArrayList<>();
        criarBaralho();
    }

    private void criarBaralho() {
        for (Naipe naipe : Naipe.values()) {
            for (Valor valor : Valor.values()) {
                if (isCartaValida(valor, naipe)) {
                    cartas.add(new Carta(valor, naipe));
                }
            }
        }
    }

    private boolean isCartaValida(Valor valor, Naipe naipe) {
        switch (valor) {
            case QUATRO_PAUS: return naipe == Naipe.PAUS;
            case SETE_COPAS: return naipe == Naipe.COPAS;
            case AS_ESPADAS: return naipe == Naipe.ESPADAS;
            case SETE_OUROS: return naipe == Naipe.OUROS;
            case AS: return naipe != Naipe.ESPADAS;
            case SETE: return naipe == Naipe.PAUS || naipe == Naipe.ESPADAS;
            case QUATRO: return naipe != Naipe.PAUS;
            default: return valor.getForca() <= 10;
        }
    }

    public void embaralhar() { Collections.shuffle(cartas); }
    public List<Carta> distribuir(int quantidade) {
        List<Carta> mao = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            if (!cartas.isEmpty()) { mao.add(cartas.remove(0)); }
        }
        return mao;
    }
}