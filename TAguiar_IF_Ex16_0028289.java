package ThomasAguiar;

/**
 * Exercício 16 - Soma de 1 a 100
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex16_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int numero = 1;
        int soma = 0;                        // acumulador começa em zero
        while (numero <= 100) {
            soma = soma + numero;            // acumula o valor atual
            numero++;
        }
        System.out.println("A soma dos números de 1 a 100 é: " + soma);
    }
}
