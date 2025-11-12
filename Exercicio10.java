import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio10 {
    static ArrayList<Integer> numeros = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("==== MENU ====");
            System.out.println("(1) Inserir número");
            System.out.println("(2) Listar números");
            System.out.println("(3) Somar números");
            System.out.println("(4) Limpar lista");
            System.out.println("(0) Sair");
            System.out.print("Opção: ");
            opcao = lerOpcao();
            switch (opcao) {
                case 1 -> inserir();
                case 2 -> listar();
                case 3 -> somar();
                case 4 -> limpar();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 0);
    }

    public static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    public static void inserir() {
        try {
            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();
            numeros.add(numero);
            System.out.println("Número adicionado!");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida!");
            scanner.nextLine();
        }
    }

    public static void listar() {
        if (numeros.isEmpty()) System.out.println("Lista vazia.");
        else System.out.println("Números: " + numeros);
    }

    public static void somar() {
        if (numeros.isEmpty()) System.out.println("Lista vazia.");
        else {
            int soma = 0;
            for (int n : numeros) soma += n;
            System.out.println("Soma: " + soma);
        }
    }

    public static void limpar() {
        numeros.clear();
        System.out.println("Lista limpa!");
    }
}
