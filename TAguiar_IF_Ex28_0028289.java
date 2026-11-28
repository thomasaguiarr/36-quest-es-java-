package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 28 - Tabuada com for
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex28_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();
    }
}
