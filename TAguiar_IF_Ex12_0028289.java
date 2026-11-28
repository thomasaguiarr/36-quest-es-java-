package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 12 - Conceito escolar
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex12_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o conceito (A, B, C ou D): ");
        char conceito = Character.toUpperCase(sc.next().charAt(0)); // aceita minúscula

        switch (conceito) {
            case 'A':
                System.out.println("Conceito A: Excelente");
                break;
            case 'B':
                System.out.println("Conceito B: Bom");
                break;
            case 'C':
                System.out.println("Conceito C: Regular");
                break;
            case 'D':
                System.out.println("Conceito D: Insuficiente");
                break;
            default:
                System.out.println("Conceito inválido!");
        }

        sc.close();
    }
}
