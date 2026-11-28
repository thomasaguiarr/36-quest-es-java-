package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 29 - Fatorial
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex29_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int n = sc.nextInt();

        if (n < 0) {  // validação: fatorial não existe para negativos
            System.out.println("Erro: o número não pode ser negativo.");
        } else {
            long fatorial = 1;               // elemento neutro da multiplicação
            for (int i = 2; i <= n; i++) {
                fatorial *= i;               // multiplica acumulando o resultado
            }
            System.out.println(n + "! = " + fatorial);
        }

        sc.close();
    }
}
