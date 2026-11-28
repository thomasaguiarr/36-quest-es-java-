package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 18 - Senha até acertar
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex18_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        String senhaCorreta = "java2026";
        System.out.print("Digite a senha: ");
        String senha = sc.nextLine();

        while (!senha.equals(senhaCorreta)) { // repete enquanto a senha estiver ERRADA
            System.out.println("Senha incorreta! Tente novamente.");
            System.out.print("Digite a senha: ");
            senha = sc.nextLine();
        }
        System.out.println("Senha correta! Acesso liberado.");

        sc.close();
    }
}
