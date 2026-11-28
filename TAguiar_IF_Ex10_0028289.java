package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 10 - Turno de estudo
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex10_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o turno (M = manhã, V = tarde, N = noite): ");
        char turno = sc.next().charAt(0);  // pega apenas a primeira letra digitada

        switch (turno) {
            case 'M':
            case 'm':                        // sem break: segue para o bloco abaixo
                System.out.println("Turno MATUTINO.");
                break;
            case 'V':
            case 'v':
                System.out.println("Turno VESPERTINO.");
                break;
            case 'N':
            case 'n':
                System.out.println("Turno NOTURNO.");
                break;
            default:
                System.out.println("Turno inválido!");
        }

        sc.close();
    }
}
