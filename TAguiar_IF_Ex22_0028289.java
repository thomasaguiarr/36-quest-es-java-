package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 22 - Tabuada com do while
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex22_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = sc.nextInt();

        int i = 1;
        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);

        sc.close();
    }
}
