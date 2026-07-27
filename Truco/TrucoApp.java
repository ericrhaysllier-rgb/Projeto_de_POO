import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TrucoApp {
    private static List<Jogador> jogadoresCadastrados = new ArrayList<>();
    private static List<Dupla> duplasCadastradas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Jogo de Truco Mineiro!");
        int opcao;
        do {
            exibirMenu();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1; // Opção inválida
            }

            switch (opcao) {
                case 1:
                    cadastrarJogadores(); 
                    break;
                case 2:
                    cadastrarDupla();
                    break;
                case 3:
                    iniciarJogo();
                    break;
                case 4:
                    exibirEstatisticas();
                    break;
                case 0:
                    System.out.println("Saindo do jogo. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Cadastrar 2 Jogadores"); 
        System.out.println("2. Cadastrar Dupla");
        System.out.println("3. Iniciar Jogo");
        System.out.println("4. Exibir Estatísticas das Duplas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarJogadores() {
        System.out.println("--- Cadastro de 2 Jogadores ---");
        for (int i = 1; i <= 2; i++) {
            System.out.print("Digite o nome do jogador " + i + ": ");
            String nome = scanner.nextLine();
            jogadoresCadastrados.add(new Jogador(nome));
            System.out.println("Jogador '" + nome + "' cadastrado com sucesso!");
        }
        System.out.println("Dois jogadores foram cadastrados.");
    }


    private static void cadastrarDupla() {
        if (jogadoresCadastrados.size() < 2) {
            System.out.println("É necessário ter pelo menos 2 jogadores cadastrados.");
            return;
        }
        System.out.println("Jogadores disponíveis:");
        for (int i = 0; i < jogadoresCadastrados.size(); i++) {
            System.out.println((i + 1) + ": " + jogadoresCadastrados.get(i).getNome());
        }
        System.out.print("Escolha o número do primeiro jogador: ");
        int index1 = Integer.parseInt(scanner.nextLine()) - 1;
        System.out.print("Escolha o número do segundo jogador: ");
        int index2 = Integer.parseInt(scanner.nextLine()) - 1;

        if (index1 < 0 || index1 >= jogadoresCadastrados.size() || index2 < 0 || index2 >= jogadoresCadastrados.size() || index1 == index2) {
            System.out.println("Seleção de jogadores inválida.");
            return;
        }
        Jogador j1 = jogadoresCadastrados.get(index1);
        Jogador j2 = jogadoresCadastrados.get(index2);
        System.out.print("Digite o nome da dupla: ");
        String nomeDupla = scanner.nextLine();
        duplasCadastradas.add(new Dupla(nomeDupla, j1, j2));
        System.out.println("Dupla " + nomeDupla + " cadastrada com sucesso!");
    }

    private static void iniciarJogo() {
        if (duplasCadastradas.size() < 2) {
            System.out.println("É necessário cadastrar pelo menos 2 duplas para iniciar um jogo.");
            return;
        }
        System.out.println("Duplas disponíveis:");
        for (int i = 0; i < duplasCadastradas.size(); i++) {
            System.out.println((i + 1) + ": " + duplasCadastradas.get(i).getNome());
        }
        System.out.print("Escolha o número da primeira dupla: ");
        int indexDupla1 = Integer.parseInt(scanner.nextLine()) - 1;
        System.out.print("Escolha o número da segunda dupla: ");
        int indexDupla2 = Integer.parseInt(scanner.nextLine()) - 1;

        if (indexDupla1 < 0 || indexDupla1 >= duplasCadastradas.size() || indexDupla2 < 0 || indexDupla2 >= duplasCadastradas.size() || indexDupla1 == indexDupla2) {
            System.out.println("Seleção de duplas inválida.");
            return;
        }
        Dupla dupla1 = duplasCadastradas.get(indexDupla1);
        Dupla dupla2 = duplasCadastradas.get(indexDupla2);
        GerenciadorDeJogo jogo = new GerenciadorDeJogo(dupla1, dupla2, scanner);
        jogo.iniciarQueda();
    }

    private static void exibirEstatisticas() {
        System.out.println("\n--- ESTATÍSTICAS ---");
        if (duplasCadastradas.isEmpty()) {
            System.out.println("Nenhuma dupla cadastrada.");
            return;
        }
        for (Dupla dupla : duplasCadastradas) {
            System.out.println("Dupla: " + dupla.getNome());
            System.out.println("  Quedas Jogadas: " + dupla.getQuedasJogadas());
            System.out.println("  Quedas Ganhas: " + dupla.getQuedasGanhas());
        }
    }
}