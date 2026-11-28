package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 03 - Aluno aprovado com nota 7 ou mais
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex03_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota do aluno (0 a 10): ");
        // troca vírgula por ponto para funcionar em qualquer configuração regional
        double nota = Double.parseDouble(sc.nextLine().replace(',', '.'));

        if (nota >= 7) {                     // aprovado: nota igual ou superior a 7
            System.out.println("Nota " + nota + ": aluno APROVADO.");
        } else {
            System.out.println("Nota " + nota + ": aluno REPROVADO.");
        }

        sc.close();
    }
}
