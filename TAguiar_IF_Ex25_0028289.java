package ThomasAguiar;

/**
 * Exercício 25 - Números de 1 a 100
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex25_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");

        for (int i = 1; i <= 100; i++) {     // inicialização; condição; atualização
            System.out.print(i + " ");
            if (i % 10 == 0) {               // quebra a linha a cada 10 números
                System.out.println();
            }
        }
    }
}
