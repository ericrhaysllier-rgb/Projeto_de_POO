# Jogo de Truco em Java (POO)

Este é um projeto desenvolvido em Java com foco na aplicação de conceitos de Programação Orientada a Objetos (POO), modelando e recriando a lógica e as regras do clássico jogo de cartas brasileiro, o **Truco**.

## Estrutura do Projeto
Analisando a estrutura de arquivos, o projeto foi arquitetado separando bem as responsabilidades. Abaixo está a descrição dos principais componentes do sistema:

- **`Carta.java` / `Naipe.java` / `Valor.java`**: Formam a base do baralho. Utilizam provavelmente Enums (`Naipe`, `Valor`) para definir as cartas válidas do jogo e estabelecer a hierarquia de força (do 4 ao 3, considerando as manilhas).
- **`Baralho.java`**: Classe responsável por instanciar o conjunto de cartas, realizar o embaralhamento e lidar com a distribuição das mãos para os jogadores no início de cada rodada.
- **`Jogador.java`**: Representa a entidade do jogador, armazenando suas informações (como nome) e as cartas que ele possui na mão no momento.
- **`Dupla.java`**: Classe que agrupa dois jogadores em uma equipe. É fundamental para gerenciar o trabalho em equipe e computar os tentos (pontuação) globais do time.
- **`GerenciadorDeJogo.java`**: É o "motor" (Controller) da aplicação. Ele orquestra o fluxo da partida, controla de quem é o turno, avalia qual carta é a mais forte da mesa, define os vencedores das mãos e processa os pedidos de Truco, Seis, Nove e Doze.
- **`TrucoApp.java`**: É a classe principal (que contém o método `public static void main`). Funciona como o ponto de entrada da aplicação, inicializando o ambiente e interagindo com os jogadores via console ou interface.

## Tecnologias Utilizadas

- **Linguagem:** Java
- **Paradigma:** Programação Orientada a Objetos (Classes, Objetos, Encapsulamento, Associações)

##  Como Compilar e Executar

Para rodar este projeto, você precisará ter o **Java Development Kit (JDK)** instalado no seu computador.

1. Abra o terminal e navegue até o diretório raiz do projeto, na pasta `Truco/`:
      bash
   cd caminho/para/o/projeto/Truco/
   

2. Compile todos os arquivos de código-fonte (`.java`):
      bash
   javac *.java
   
   *(Isso irá gerar os arquivos `.class` que a Máquina Virtual do Java consegue ler)*

3. Execute a aplicação através da classe principal:
      bash
   java TrucoApp
   

##  Funcionalidades Esperadas (Regras do Jogo)

- Distribuição de 3 cartas por jogador a cada mão.
- Definição da carta "Vira" e das Manilhas da rodada.
- Sistema de melhor de 3 rodadas para ganhar os tentos da mão.
- Mecânica de apostas (chamada de Truco).
