import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private List<Carta> mao;

    public Jogador(String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<Carta> getMao() { return mao; }
    public void setMao(List<Carta> mao) { this.mao = mao; }
    
    public Carta jogarCarta(int index) {
        return mao.remove(index);
    }

    public void exibirMao() {
        System.out.println("--- Mão de " + nome + " ---");
        for (int i = 0; i < mao.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + mao.get(i));
        }
    }
}