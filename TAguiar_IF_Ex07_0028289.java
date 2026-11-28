package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 07 - Dia da semana
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex07_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número de 1 a 7: ");
        int dia = sc.nextInt();

        switch (dia) {
            case 1: System.out.println("Domingo");       break;
            case 2: System.out.println("Segunda-feira"); break;
            case 3: System.out.println("Terça-feira");   break;
            case 4: System.out.println("Quarta-feira");  break;
            case 5: System.out.println("Quinta-feira");  break;
            case 6: System.out.println("Sexta-feira");   break;
            case 7: System.out.println("Sábado");        break;
            default: System.out.println("Número inválido! Use de 1 a 7."); // outro valor
        }

        sc.close();
    }
}
