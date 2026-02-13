package livraria;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        List<String> lista = new ArrayList<>();

        Menu menu = new Menu();
        menu.menu(sc, lista);
    }
}
class Menu{
    private Decidir decisoes = new Decidir();

    public void menu(Scanner sc, List<String> lista){
        while (true){
            System.out.print("\033[H\033[2J");  // Famoso limpa terminal (GAMBIARRA)
            System.out.flush();

            System.out.println("=== MENU ===\n");
            System.out.print("1. Criar Livro\n2. Ver Livros\n3. Remover Livros\n4. Sair\n\n>> ");
            decisoes.decidir(sc, lista);
        }
    }
}
class Decidir{
    private CriarLivro criacaoLivros = new CriarLivro();
    private VerLivros verLivros = new VerLivros();
    private RemoverLivros remover = new RemoverLivros();

    public void decidir(Scanner sc, List<String> lista){
        try {
            int escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha){
                case 1 -> criacaoLivros.criarLivro(sc, lista);
                case 2 -> verLivros.verLivros(sc, lista);
                case 3 -> remover.removerLivros(sc, lista);
                case 4 -> System.exit(0);
                default -> System.out.println("erro, escolha um número válido.");
            }
        } catch (Exception e) {
            System.out.println("Erros: Letras não são válidas.");
            sc.next();
        }
    }
}
class CriarLivro{
    public void criarLivro(Scanner sc, List<String> lista){
        try {
            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("== Criação de livros ==\n");
            System.out.println("Escolha os livros ou aperte 's' para sair\n");
            System.out.println("*limite de 20 livros.\n\n");

            for (int i = 1; i <= 20; i++) {
                System.out.print("Nome do livro: ");
                String nomeLivro = sc.nextLine();

                if (nomeLivro.equalsIgnoreCase("s")){
                    break;
                }
                else if (nomeLivro.isBlank()){
                    System.out.print("\033[H\033[2J");
                    System.out.flush();

                    System.out.println("\nOpa opa, não vale nomes vazios\n");
                    continue;
                }

                lista.add(nomeLivro);

                System.out.print("\033[H\033[2J");
                System.out.flush();

                System.out.println("\n" + nomeLivro + " Foi salvo!\n");
            }
        } catch (Exception e) {
            System.out.println("erros, tendi nada");
            sc.next();
        }
    }
}
class VerLivros{
    public void verLivros(Scanner sc, List<String> lista){
        while (true){
            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("=== Lista de Livros ===\n");

            for (String livro : lista) {
                System.out.println("-> " + livro);
            }
            System.out.println("\nTotal de livros: " + lista.size());

            System.out.print("\nDeseja remover um livro ou sair?\n");
            System.out.print("\nAperte 's' para sair\n>> ");
            String escolher = sc.nextLine();

            if (escolher.equalsIgnoreCase("s")){
                break;
            }
        }
    }
}
class RemoverLivros{
    public void removerLivros(Scanner sc, List<String> lista){
        if (lista.isEmpty()) {
            System.out.println("\nA lista está vazia! Nada para remover.");
            System.out.println("Pressione Enter para voltar...");
            sc.nextLine();
            return;
        }

        System.out.println("=== Remover Livro ===\n");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }

        System.out.print("\nDigite o número do livro que deseja remover: ");
        try {
            int indexParaRemover = sc.nextInt();
            sc.nextLine();

            lista.remove(indexParaRemover - 1);
            System.out.println("Livro removido com sucesso!");

        } catch (Exception e) {
            System.out.println("Ocorreu um erro. Verifique se o número é válido.");
            sc.nextLine();
        }
    }
}
