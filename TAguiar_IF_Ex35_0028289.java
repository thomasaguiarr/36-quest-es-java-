package ThomasAguiar;

/**
 * Exercício 35 - Contar números pares
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex35_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int[] numeros = {3, 8, 15, 22, 7, 10, 41, 6, 18, 9};
        int quantidadePares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {       // número par
                quantidadePares++;
            }
        }
        System.out.println("Quantidade de números pares: " + quantidadePares);
    }
}
