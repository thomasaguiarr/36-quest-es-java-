package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 11 - Operação matemática
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex11_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        System.out.print("Escolha a operação (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println(a + " + " + b + " = " + (a + b));
                break;
            case '-':
                System.out.println(a + " - " + b + " = " + (a - b));
                break;
            case '*':
                System.out.println(a + " * " + b + " = " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println(a + " / " + b + " = " + ((double) a / b));
                } else {
                    System.out.println("Não é possível dividir por zero!");
                }
                break;
            default:
                System.out.println("Operação inválida!");
        }

        sc.close();
    }
}
