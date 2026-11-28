package ThomasAguiar;

/**
 * Exercício 30 - Soma dos pares de 1 a 100
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex30_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int soma = 0;
        for (int i = 2; i <= 100; i += 2) {  // apenas números pares
            soma += i;
        }
        System.out.println("A soma dos números pares de 1 a 100 é: " + soma);
    }
}
