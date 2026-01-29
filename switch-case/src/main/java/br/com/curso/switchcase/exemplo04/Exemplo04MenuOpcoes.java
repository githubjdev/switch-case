
package br.com.curso.switchcase.exemplo04;

import java.util.Scanner;

public class Exemplo04MenuOpcoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Consultar saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1: System.out.println("Consultando saldo"); break;
            case 2: System.out.println("Depositando"); break;
            case 3: System.out.println("Sacando"); break;
            default: System.out.println("Opção inválida");
        }

        scanner.close();
    }
}
