package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 09 - Menu de opções
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex09_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.println("===== MENU =====");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Consultar");
        System.out.println("3 - Sair");
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Opção escolhida: CADASTRAR.");
                break;
            case 2:
                System.out.println("Opção escolhida: CONSULTAR.");
                break;
            case 3:
                System.out.println("Saindo do sistema... Até logo!");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        sc.close();
    }
}
