package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 24 - Número positivo válido
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex24_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        int numero;
        do {
            System.out.print("Digite um número positivo: ");
            numero = sc.nextInt();
            if (numero <= 0) {
                System.out.println("Valor inválido! Digite um número maior que zero.");
            }
        } while (numero <= 0);               // repete enquanto o valor for inválido
        System.out.println("Número válido digitado: " + numero);

        sc.close();
    }
}
