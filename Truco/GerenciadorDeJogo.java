import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GerenciadorDeJogo {

    private Dupla dupla1, dupla2;
    private Scanner scanner;
    private int dealerIndex = 0;

    public GerenciadorDeJogo(Dupla dupla1, Dupla dupla2, Scanner scanner) {
        this.dupla1 = dupla1;
        this.dupla2 = dupla2;
        this.scanner = scanner;
    }

    public void iniciarQueda() {
        System.out.println("\n--- INICIANDO NOVA QUEDA ---");
        System.out.println(dupla1.getNome() + " VS " + dupla2.getNome());
        dupla1.incrementaQuedasJogadas();
        dupla2.incrementaQuedasJogadas();

        int vitoriasDupla1 = 0, vitoriasDupla2 = 0;
        while (vitoriasDupla1 < 2 && vitoriasDupla2 < 2) {
            Dupla vencedoraJogo = jogarJogo();
            if (vencedoraJogo == null) { // Caso de empate no jogo (raro, mas possível)
                continue;
            }
            if (vencedoraJogo.equals(dupla1)) vitoriasDupla1++;
            else vitoriasDupla2++;
            System.out.println("PLACAR DA QUEDA: " + dupla1.getNome() + " " + vitoriasDupla1 + " x " + vitoriasDupla2 + " " + dupla2.getNome());
        }

        if (vitoriasDupla1 > vitoriasDupla2) {
            System.out.println("\n*** DUPLA " + dupla1.getNome() + " VENCEU A QUEDA! ***");
            dupla1.incrementaQuedasGanhas();
        } else {
            System.out.println("\n*** DUPLA " + dupla2.getNome() + " VENCEU A QUEDA! ***");
            dupla2.incrementaQuedasGanhas();
        }
    }

    private Dupla jogarJogo() {
        dupla1.setPontosNoJogo(0);
        dupla2.setPontosNoJogo(0);
        System.out.println("\n-- Novo jogo iniciado. Objetivo: 12 pontos. --");

        while (dupla1.getPontosNoJogo() < 12 && dupla2.getPontosNoJogo() < 12) {
            // Se jogarMao retornar false, significa que a mão terminou por abandono (correram)
            // e o jogo pode ter acabado.
            if (!jogarMao()) {
                break;
            }
            System.out.println("PLACAR DO JOGO: " + dupla1.getNome() + " " + dupla1.getPontosNoJogo() + " x " + dupla2.getPontosNoJogo() + " " + dupla2.getNome());
        }

        if (dupla1.getPontosNoJogo() >= 12) return dupla1;
        if (dupla2.getPontosNoJogo() >= 12) return dupla2;
        return null; // Jogo interrompido ou empatado
    }

    // ALTERADO: Método agora retorna um booleano para indicar se a mão foi concluída
    private boolean jogarMao() {
        int valorMao = 1;
        boolean maoDeDez = (dupla1.getPontosNoJogo() >= 10 || dupla2.getPontosNoJogo() >= 10);
        if(maoDeDez && dupla1.getPontosNoJogo() != dupla2.getPontosNoJogo()) {
             System.out.println("\n!!! MÃO DE DEZ / ONZE !!!");
             valorMao = 3;
        }

        Baralho baralho = new Baralho();
        baralho.embaralhar();
        List<Jogador> jogadores = List.of(dupla1.getJogador1(), dupla2.getJogador1(), dupla1.getJogador2(), dupla2.getJogador2());
        for (Jogador j : jogadores) j.setMao(baralho.distribuir(3));

        List<Jogador> ordemJogadores = definirOrdemDeJogo(jogadores);
        
        int[] vitoriasVaza = new int[2]; // [0] -> dupla1, [1] -> dupla2
        int[] empates = {0};
        Dupla ultimaDuplaATrucar = null;

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- VAZA " + i + " (mão valendo " + valorMao + " pontos) ---");
            Map<Jogador, Carta> cartasNaMesa = new HashMap<>();
            Jogador vencedorVaza = null;
            Carta maiorCarta = null;
            boolean empateVaza = false;

            for (Jogador jogadorAtual : ordemJogadores) {
                System.out.println("\nVez de: " + jogadorAtual.getNome());
                jogadorAtual.exibirMao();

                boolean acaoValida = false;
                while (!acaoValida) {
                    System.out.print("Ações: [1-" + jogadorAtual.getMao().size() + "] Jogar Carta | [T] TRUCO -> ");
                    String acao = scanner.nextLine().toUpperCase();

                    if (acao.equals("T")) {
                        Dupla duplaDesafiante = dupla1.contemJogador(jogadorAtual) ? dupla1 : dupla2;
                        
                        // Checagem de Mão de Onze/Dez
                        if (maoDeDez && duplaDesafiante.getPontosNoJogo() >= 10) {
                            System.out.println("NÃO PODE TRUCAR NA MÃO DE DEZ/ONZE! " + duplaDesafiante.getNome() + " perdeu a mão!");
                            (duplaDesafiante.equals(dupla1) ? dupla2 : dupla1).adicionaPontos(3);
                            return true; // Termina a mão
                        }

                        if (duplaDesafiante.equals(ultimaDuplaATrucar)) {
                            System.out.println("Sua dupla já fez a última aposta. Aguarde a resposta.");
                            continue;
                        }

                        // NOVO: Lógica de truco refeita para ser escalável
                        int resultadoTruco = processarPedidoTruco(jogadorAtual, valorMao, ultimaDuplaATrucar);
                        
                        if (resultadoTruco == -1) { // -1 significa que correram
                            return false; // Mão e potencialmente o jogo acabaram
                        } else if (resultadoTruco > valorMao) { // A aposta foi aceita e aumentada
                            valorMao = resultadoTruco;
                            ultimaDuplaATrucar = dupla1.contemJogador(jogadorAtual) ? dupla1 : dupla2; // A dupla que trucou
                        }
                        // Se resultadoTruco == valorMao, nada acontece, só continua o jogo.
                    } else {
                        try {
                            int cartaIndex = Integer.parseInt(acao) - 1;
                            Carta cartaJogada = jogadorAtual.jogarCarta(cartaIndex);
                            cartasNaMesa.put(jogadorAtual, cartaJogada);
                            System.out.println(jogadorAtual.getNome() + " jogou: " + cartaJogada);

                            if (maiorCarta == null || cartaJogada.getForca() > maiorCarta.getForca()) {
                                maiorCarta = cartaJogada;
                                vencedorVaza = jogadorAtual;
                                empateVaza = false;
                            } else if (cartaJogada.getForca() == maiorCarta.getForca()) {
                                empateVaza = true;
                            }
                            acaoValida = true;
                        } catch (Exception e) {
                            System.out.println("Ação inválida.");
                        }
                    }
                } 
            }

            if (empateVaza) {
                System.out.println("--- VAZA EMPATADA (" + i + "ª) ---");
                empates[0]++;
            } else {
                Dupla duplaVencedora = dupla1.contemJogador(vencedorVaza) ? dupla1 : dupla2;
                System.out.println("--- " + vencedorVaza.getNome() + " (" + duplaVencedora.getNome() + ") venceu a " + i + "ª vaza! ---");
                if (duplaVencedora.equals(dupla1)) vitoriasVaza[0]++;
                else vitoriasVaza[1]++;
                ordemJogadores = definirOrdemDeJogo(jogadores, vencedorVaza);
            }
            
            // Verifica se a mão já acabou
            Dupla vencedoraMao = checarVencedorAntecipado(vitoriasVaza, empates);
            if (vencedoraMao != null) {
                System.out.println(">> Dupla " + vencedoraMao.getNome() + " venceu a mão!");
                vencedoraMao.adicionaPontos(valorMao);
                return true;
            }
        }

        // Determina vencedor da MÃO no final das 3 vazas
        determinarVencedorDaMao(vitoriasVaza, empates, valorMao, jogadores);
        dealerIndex = (dealerIndex + 1) % 4;
        return true;
    }

    // NOVO: Método dedicado para processar a lógica de truco
    private int processarPedidoTruco(Jogador desafiante, int valorAtual, Dupla ultimoApostador) {
        Dupla duplaDesafiante = dupla1.contemJogador(desafiante) ? dupla1 : dupla2;
        Dupla duplaDesafiada = duplaDesafiante.equals(dupla1) ? dupla2 : dupla1;

        int proximoValor = valorAtual == 1 ? 3 : valorAtual + 3;
        if (proximoValor > 12) {
            System.out.println("A aposta já está no máximo!");
            return valorAtual;
        }

        System.out.println("\n" + desafiante.getNome() + " pediu " + (proximoValor == 3 ? "TRUCO" : "VALE " + proximoValor) + "!");
        
        while(true) {
            System.out.print("Dupla " + duplaDesafiada.getNome() + ", vocês querem? [A]ceitar, [C]orrer");
            if (proximoValor < 12) {
                System.out.print(" ou [AUMENTAR] para " + (proximoValor + 3));
            }
            System.out.print("? -> ");

            String resposta = scanner.nextLine().toUpperCase();
            if (resposta.equals("C")) {
                System.out.println(duplaDesafiada.getNome() + " correu! " + duplaDesafiante.getNome() + " vence a mão e ganha " + valorAtual + " ponto(s).");
                duplaDesafiante.adicionaPontos(valorAtual);
                return -1; // Sinaliza que a mão acabou
            } else if (resposta.equals("A")) {
                System.out.println("ACEITO! A mão agora vale " + proximoValor + " pontos!");
                if (proximoValor == 12) {
                    System.out.println("!!! VALENDO O JOGO !!!");
                }
                return proximoValor;
            } else if (resposta.equals("AUMENTAR") && proximoValor < 12) {
                // Inverte os papéis
                valorAtual = proximoValor;
                proximoValor = valorAtual + 3;
                Dupla temp = duplaDesafiante;
                duplaDesafiante = duplaDesafiada;
                duplaDesafiada = temp;
                System.out.println("\n" + duplaDesafiante.getNome() + " AUMENTOU A APOSTA PARA " + proximoValor + "!");
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
    
    // NOVO: Método para verificar se a mão terminou antes da 3ª vaza
    private Dupla checarVencedorAntecipado(int[] vitorias, int[] empates) {
        // Alguém ganhou 2 vazas
        if (vitorias[0] == 2) return dupla1;
        if (vitorias[1] == 2) return dupla2;

        // Ganhou a primeira e empatou a segunda ("Primeira vai à missa")
        if (empates[0] >= 1) {
            if (vitorias[0] == 1) return dupla1;
            if (vitorias[1] == 1) return dupla2;
        }
        return null;
    }
    
    // ALTERADO: Lógica de pontuação agora verifica se o jogo acabou (Vale 12)
    private void determinarVencedorDaMao(int[] vitorias, int[] empates, int valorMao, List<Jogador> jogadores) {
        Dupla vencedora = null;
        if(vitorias[0] > vitorias[1]) {
            vencedora = dupla1;
        } else if (vitorias[1] > vitorias[0]) {
            vencedora = dupla2;
        } else { // Empatou em vitórias (ex: 1v, 1d, 1e)
            // A lógica de desempate já foi tratada em checarVencedorAntecipado
            // Se chegou aqui com empate (1x1), quem ganhou a primeira leva
            System.out.println(">> Mão empatada! Ninguém marcou pontos.");
            return;
        }

        System.out.println(">> Dupla " + vencedora.getNome() + " venceu a mão!");
        if (valorMao == 12) {
            System.out.println("E VENCEU O JOGO!");
            vencedora.setPontosNoJogo(12);
        } else {
            vencedora.adicionaPontos(valorMao);
        }
    }

    private List<Jogador> definirOrdemDeJogo(List<Jogador> jogadores) {
        List<Jogador> ordem = new ArrayList<>();
        int maoIndex = (dealerIndex + 1) % 4;
        for (int i = 0; i < 4; i++) {
            ordem.add(jogadores.get((maoIndex + i) % 4));
        }
        System.out.println(jogadores.get(dealerIndex).getNome() + " distribui as cartas.");
        System.out.println(ordem.get(0).getNome() + " é o primeiro a jogar.");
        return ordem;
    }
    
    private List<Jogador> definirOrdemDeJogo(List<Jogador> jogadores, Jogador primeiroAJogar) {
        List<Jogador> ordem = new ArrayList<>();
        int startIndex = jogadores.indexOf(primeiroAJogar);
        for(int i = 0; i < 4; i++){
            ordem.add(jogadores.get((startIndex + i) % 4));
        }
        return ordem;
    }
}