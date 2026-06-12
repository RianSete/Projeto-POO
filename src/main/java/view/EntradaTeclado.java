package main.java.view;

import java.util.Scanner;

public class EntradaTeclado {
    private static final Scanner scanner = new Scanner(System.in);

    public static String lerTexto() {
        return scanner.nextLine().trim();
    }

    public static int lerInteiro() {
        while (true) {
            try {
                int valor = scanner.nextInt();
                scanner.nextLine(); // Limpa o buffer do teclado
                return valor;
            } catch (Exception e) {
                scanner.nextLine(); // Limpa o buffer em caso de erro
                System.out.print("Entrada invalida! Digite um numero inteiro: ");
            }
        }
    }
}