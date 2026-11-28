package ThomasAguiar;

import java.util.Scanner;

/**
 * Exercício 08 - Nome do mês
 * Aluno: Thomas Aguiar - RA: 0028289
 */
public class TAguiar_IF_Ex08_0028289 {

    public static void main(String[] args) {
        System.out.println("ALUNO: Thomas Aguiar - RA: 0028289");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número do mês (1 a 12): ");
        int mes = sc.nextInt();
        String nome;                         // guarda o nome do mês escolhido

        switch (mes) {
            case 1:  nome = "Janeiro";   break;
            case 2:  nome = "Fevereiro"; break;
            case 3:  nome = "Março";     break;
            case 4:  nome = "Abril";     break;
            case 5:  nome = "Maio";      break;
            case 6:  nome = "Junho";     break;
            case 7:  nome = "Julho";     break;
            case 8:  nome = "Agosto";    break;
            case 9:  nome = "Setembro";  break;
            case 10: nome = "Outubro";   break;
            case 11: nome = "Novembro";  break;
            case 12: nome = "Dezembro";  break;
            default: nome = "Mês inválido";
        }
        System.out.println("Resultado: " + nome);

        sc.close();
    }
}
