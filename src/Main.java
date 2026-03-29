import LinearStructureImpl.*;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * author: Luiz Brito
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Exercícios ED - 2026/1");
        System.out.println("ADS/3 TRI - 2026");
        System.out.println("por: Luiz Miguel Xavier de Brito");

        Scanner scanner = new Scanner(System.in);

        System.out.print("\n");
        ex01(scanner);
        System.out.println("-----------------------------------------");

        ex02(scanner);
        System.out.println("-----------------------------------------");

        ex03(scanner);
        System.out.println("-----------------------------------------");

        ex04(scanner);
        System.out.println("-----------------------------------------");

        ex05(scanner);

        scanner.close();
    }

    /**
     * 1. Escreva um programa que armazene 10 nomes dados pelo usuário em uma
     * pilha. Após sua entrada, remover os nomes iniciados por vogais, mantendo a
     * sequência dos nomes. É permitido o uso de uma estrutura de dados auxiliar.
     *
     */
    private static void ex01(Scanner scanner) {
        System.out.println("Ex01: Nomes em uma pilha");

        Stack pilha = new Stack(10);
        Stack pilhaAux = new Stack(10);

        IntStream.range(0, 10).forEach(i -> {
            System.out.print("Digite o nome " + (i+1) + ": ");
            pilha.add(scanner.nextLine());
        });

        System.out.println("\nRemovendo nomes que iniciados por vogais...");
        while (!pilha.isEmpty()) {
            String nome = (String) pilha.remove();
            char inicial = nome.toUpperCase().charAt(0);

            // se nao começa com vogal, guarda no auxiliar
            if (inicial != 'A' && inicial != 'E' && inicial != 'I' && inicial != 'O' && inicial != 'U') {
                pilhaAux.add(nome);
            }
        }

        // devolve para a pilha original, restaurar a ordem correta
        while (!pilhaAux.isEmpty()) pilha.add(pilhaAux.remove());

        System.out.println("Pilha resultante (sem vogais): " + pilha.toString());
    }

    /**
     * 2. Reescreva o programa (1), armazenando os nomes numa fila e sem
     * uso de uma estrutura de dados auxiliar.
     */
    private static void ex02(Scanner scanner) {
        System.out.println("Ex02: Nomes em uma Fila");

        Queue fila = new Queue(10);

        IntStream.range(0, 10).forEach(i -> {
            System.out.print("Digite o nome " + (i+1) + ": ");
            fila.add(scanner.nextLine());
        });

        System.out.println("\nRemovendo nomes que iniciados por vogais...");
        int initialLength = fila.length();
        for (int i = 0; i < initialLength; i++) {
            String nome = (String) fila.remove();
            char inicial = nome.toUpperCase().charAt(0);

            // se nao for vogal, ele volta para o fim da fila
            if (inicial != 'A' && inicial != 'E' && inicial != 'I' && inicial != 'O' && inicial != 'U')
                fila.add(nome);
        }

        System.out.println("Fila final (sem vogais): " + fila.toString());
    }

    /**
     * 3. Reescreva o programa (1), armazenando os nomes numa lista e
     * sem uso de uma estrutura de dados auxiliar.
     */
    public static void ex03(Scanner scanner) {
        System.out.println("Ex03: Nomes em uma Lista");

        List lista = new List(10);

        IntStream.range(0, 10).forEach(i -> {
            System.out.print("Digite o nome " + (i+1) + ": ");
            lista.add(scanner.nextLine());
        });

        System.out.println("\nRemovendo nomes que iniciados por vogais...");
        for (int i = lista.length()-1 ; i >= 0; i--) {
            String nome = (String) lista.element(i);
            char inicial = nome.toUpperCase().charAt(0);

            // se for vogal, remove da lista
            if (inicial == 'A' || inicial == 'E' || inicial == 'I' || inicial == 'O' || inicial == 'U')
                lista.remove(i);
        }

        System.out.println("Lista resultante (sem vogais): " + lista.toString());
    }

    /**
     * 4. Gere, como uma sequência de strings, as cartas de um baralho comum
     * [A, 2,.., 10, V, D, R]* [P(aus), C(opas), E(spadas), O(uro)], armazenando numa
     * pilha. Remova as strings separando-as
     * em duas pilhas para separar cartas pretas e vermelhas.
     */
    public static void ex04(Scanner scanner) {
        System.out.println("Ex04: Baralho em uma pilha");

        Stack pilhaPrincipal = new Stack(52);
        Stack pilhaPretas = new Stack(52);
        Stack pilhaVermelhas = new Stack(52);

        String[] valores = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "V", "D", "R"};
        String[] naipes = {"P", "C", "E", "O"}; // Paus, Copas, Espadas, Ouro

        for (String naipe : naipes) {
            for (String valor : valores)
                pilhaPrincipal.add(valor + naipe);
        }

        System.out.println("Separando as cartas...");
        while (!pilhaPrincipal.isEmpty()) {
            String carta = (String) pilhaPrincipal.remove();

            // verifia o último caractere da String (o naipe)
            if (carta.endsWith("P") || carta.endsWith("E")) {

                // paus e espadas são pretas
                pilhaPretas.add(carta);
            } else {
                // copas e ouros são vermelhas
                pilhaVermelhas.add(carta);
            }
        }

        System.out.println("Cartas Pretas (" + pilhaPretas.length() + "): " + pilhaPretas.toString());
        System.out.println("Cartas Vermelhas (" + pilhaVermelhas.length() + "): " + pilhaVermelhas.toString());
    }

    /**
     * 5. Implemente um Deque (Double Ended Queue), isto é, uma fila duplamente
     * terminada, onde as operações de adição e remoção podem ocorrer em
     * seus dois extremos (início e fim). Utilize separadamente as duas estratégias
     * vistas:
     *  decoração de lista; e  subclasse de estrutura linear.
     */
    public static void ex05(Scanner scanner) {
        System.out.println("Ex05: Implementando um deque com duas estratégias");

        // subclasse
        DequeSubclass dequeSub = new DequeSubclass(5);
        dequeSub.addLast("B");
        dequeSub.addFirst("A");
        dequeSub.addLast("C");
        System.out.println("Deque por Subclasse : " + dequeSub);

        // decoração
        DequeDecoration dequeDec = new DequeDecoration(5);
        dequeDec.addLast("2");
        dequeDec.addFirst("1");
        dequeDec.addLast("3");
        dequeDec.removeFirst();
        System.out.println("Deque por Decoração: " + dequeDec);
    }
}