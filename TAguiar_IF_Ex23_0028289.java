package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 23 - Menu até sair
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex23_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Consultar");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu CADASTRAR.");
            } else if (opcao == 2) {
                System.out.println("Você escolheu CONSULTAR.");
            } else if (opcao == 3) {
                System.out.println("Encerrando o programa...");
            } else {
                System.out.println("Opção inválida!");
            }
        } while (opcao != 3);                // repete até escolher sair

        sc.close();
    }
}
