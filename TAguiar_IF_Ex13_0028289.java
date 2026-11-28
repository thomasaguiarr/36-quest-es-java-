package ThomasAguiar;

/**
 * Exercício 13 - Números de 1 a 10
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex13_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        int contador = 1;                    // inicialização
        while (contador <= 10) {             // condição testada ANTES de cada volta
            System.out.println(contador);
            contador++;                      // atualização: evita laço infinito
        }
    }
}
