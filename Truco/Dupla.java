public class Dupla {
    private String nome;
    private Jogador jogador1;
    private Jogador jogador2;
    private int quedasGanhas;
    private int quedasJogadas;
    private int pontosNoJogo;

    public Dupla(String nome, Jogador jogador1, Jogador jogador2) {
        this.nome = nome;
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.quedasGanhas = 0;
        this.quedasJogadas = 0;
        this.pontosNoJogo = 0;
    }

    public String getNome() { return nome; }
    public Jogador getJogador1() { return jogador1; }
    public Jogador getJogador2() { return jogador2; }
    public int getQuedasGanhas() { return quedasGanhas; }
    public int getQuedasJogadas() { return quedasJogadas; }
    public int getPontosNoJogo() { return pontosNoJogo; }
    public void setPontosNoJogo(int pontos) { this.pontosNoJogo = pontos; }
    public void adicionaPontos(int pontos) { this.pontosNoJogo += pontos; }
    public void incrementaQuedasJogadas() { this.quedasJogadas++; }
    public void incrementaQuedasGanhas() { this.quedasGanhas++; }
    
    public boolean contemJogador(Jogador j) {
        return jogador1.equals(j) || jogador2.equals(j);
    }

    @Override
    public String toString() {
        return "Dupla: " + nome + " (Jogadores: " + jogador1.getNome() + " e " + jogador2.getNome() + ")";
    }
}