package ThomasAguiar;

/**
 * Exercício 20 - Ímpares de 1 a 19
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex20_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int numero = 1;
        do {
            System.out.println(numero);
            numero += 2;                     // pula de 2 em 2: 1, 3, 5...
        } while (numero <= 19);
    }
}
