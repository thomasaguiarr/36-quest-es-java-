package ThomasAguiar;

/**
 * Exercício 33 - Média de seis notas
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex33_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        double[] notas = {7.5, 8.0, 6.5, 9.0, 5.5, 8.5};
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];                // acumula cada nota
        }
        double media = soma / notas.length;  // média = soma / quantidade

        System.out.println("Soma das notas: " + soma);
        System.out.printf("Média das notas: %.2f%n", media);
    }
}
