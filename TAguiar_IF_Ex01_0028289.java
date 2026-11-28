package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 01 - Verificar maioridade
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex01_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();            // lê a idade digitada

        if (idade >= 18) {                   // condição: idade maior ou igual a 18
            System.out.println("Você é maior de idade.");
        } else {                             // executado quando a condição é falsa
            System.out.println("Você é menor de idade.");
        }

        sc.close();
    }
}
