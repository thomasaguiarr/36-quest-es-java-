package ThomasAguiar;

/**
 * Exercício 34 - Maior elemento
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex34_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int[] numeros = {23, 7, 91, 45, 66, 12};
        int maior = numeros[0];  // começa supondo que o primeiro é o maior
        int posicao = 0;

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {        // achou um valor maior
                maior = numeros[i];
                posicao = i;
            }
        }
        System.out.println("Maior elemento: " + maior + " (posição " + posicao + ")");
    }
}
