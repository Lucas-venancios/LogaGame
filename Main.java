import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Game {
    private String nome;
    private double preco;

    public Game(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco;
    }
}
class Usuario {
    private String nome;
    private double saldo;
    private List<Game> carrinho;

    public Usuario(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
        this.carrinho = new ArrayList<>();
    }
    

    public double getSaldo() {
        return saldo;
    }
public void setSaldo(double novoSaldo) {
    this.saldo = novoSaldo;
    System.out.println("Saldo atualizado: R$ " + saldo);
}
    public void adicionarAoCarrinho(Game game) {
        if (saldo >= game.getPreco()) {
            carrinho.add(game);
            saldo -= game.getPreco();
            System.out.println("Você comprou: " + game.getNome());
            System.out.println("Saldo atualizado: R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente para comprar " + game.getNome());
        }
    }

    public void exibirCarrinho() {
        System.out.println("\nCarrinho de " + nome + ":");
        if (carrinho.isEmpty()) {
            System.out.println("Carrinho vazio!");
        } else {
            for (Game g : carrinho) {
                System.out.println("- " + g.getNome() + " (R$ " + g.getPreco() + ")");
            }
        }
        System.out.println("Saldo restante: R$ " + saldo);
    }
}
class Loja {
    private List<Game> gamesDisponiveis;

    public Loja() {
        gamesDisponiveis = new ArrayList<>();
        gamesDisponiveis.add(new Game("The Witcher 3", 120.0));
        gamesDisponiveis.add(new Game("Minecraft", 80.0));
        gamesDisponiveis.add(new Game("GTA V", 150.0));
        gamesDisponiveis.add(new Game("Celeste", 50.0));
    }

    public void exibirGames() {
        System.out.println("\nLista de Games Disponíveis:");
        for (int i = 0; i < gamesDisponiveis.size(); i++) {
            System.out.println((i + 1) + ". " + gamesDisponiveis.get(i));
        }
    }

    public Game selecionarGame(int indice) {
        if (indice >= 0 && indice < gamesDisponiveis.size()) {
            return gamesDisponiveis.get(indice);
        }
        return null;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Loja loja = new Loja();

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite seu saldo inicial: R$ ");
        double saldo = sc.nextDouble();

        Usuario usuario = new Usuario(nome, saldo);

        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Exibir lista de games");
            System.out.println("2. Comprar game");
            System.out.println("3. Exibir carrinho");
            System.out.println("4. Alterar saldo");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    loja.exibirGames();
                    break;
                case 2:
                    loja.exibirGames();
                    System.out.print("Digite o número do game para comprar: ");
                    int escolha = sc.nextInt();
                    Game gameEscolhido = loja.selecionarGame(escolha - 1);
                    if (gameEscolhido != null) {
                        usuario.adicionarAoCarrinho(gameEscolhido);
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    break;
                case 3:
                    usuario.exibirCarrinho();
                    break;
                    case 4:
    System.out.print("Digite o novo saldo: R$ ");
    double novoSaldo = sc.nextDouble();
    usuario.setSaldo(novoSaldo);
    break;

                case 0:
                    System.out.println("Saindo da loja. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}