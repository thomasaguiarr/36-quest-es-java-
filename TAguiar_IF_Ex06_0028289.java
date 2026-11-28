package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 06 - Conferir senha
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex06_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        String senhaCadastrada = "java2026"; // senha guardada no sistema

        System.out.print("Digite a senha: ");
        String senhaDigitada = sc.nextLine();

        if (senhaDigitada.equals(senhaCadastrada)) { // equals compara o conteúdo
            System.out.println("Senha correta. Acesso liberado!");
        } else {
            System.out.println("Senha incorreta. Acesso negado!");
        }

        sc.close();
    }
}
