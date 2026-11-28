package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 02 - Verificar número positivo
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex02_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero > 0) {                    // maior que zero
            System.out.println(numero + " é um número positivo.");
        } else if (numero < 0) {             // menor que zero
            System.out.println(numero + " é um número negativo.");
        } else {                             // só resta o zero
            System.out.println("O número é zero (nem positivo, nem negativo).");
        }

        sc.close();
    }
}
