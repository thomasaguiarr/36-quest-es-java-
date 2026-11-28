package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 05 - Idade para votar
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex05_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        final int IDADE_MINIMA = 16;  // regra definida: idade mínima para votar

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade >= IDADE_MINIMA) {         // tem idade suficiente para votar
            if (idade >= 18 && idade <= 69) { // if aninhado: define se é obrigatório
                System.out.println("Você pode votar e o voto é OBRIGATÓRIO.");
            } else {
                System.out.println("Você pode votar e o voto é FACULTATIVO.");
            }
        } else {
            System.out.println("Você ainda não tem idade suficiente para votar.");
        }

        sc.close();
    }
}
