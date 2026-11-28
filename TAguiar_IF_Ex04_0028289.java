package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 04 - Verificar número par
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex04_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {  // resto da divisão por 2 igual a 0 => par
            System.out.println(numero + " é PAR.");
        } else {
            System.out.println(numero + " é ÍMPAR.");
        }

        sc.close();
    }
}
