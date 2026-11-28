package ThomasAguiar;

import java.util.Arrays;

/**
 * Exercício 36 - Alterar valor do array
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex36_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int[] numeros = {5, 10, 15, 20, 25};
        System.out.println("Array original:   " + Arrays.toString(numeros));

        numeros[2] = 99;  // altera o valor da posição 2 (terceiro elemento)

        System.out.println("Array atualizado: " + Arrays.toString(numeros));
    }
}
