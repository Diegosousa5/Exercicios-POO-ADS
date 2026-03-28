package exercicios;

import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("INFORME O SEU NOME: ");
        String nome = sc.nextLine();

        System.out.print("NOTA 1: ");
        double n1 = sc.nextDouble();

        System.out.print("NOTA 2: ");
        double n2 = sc.nextDouble();

        System.out.print("NOTA 3 (Peso 2): ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + (n3 * 2)) / 4;

        System.out.println("ALUNO: " + nome);
        System.out.printf("MÉDIA FINAL: %.2f\n", media);

        if (media >= 7) {
            System.out.println("SITUAÇÃO: APROVADO");
        } else {
            System.out.println("SITUAÇÃO: REPROVADO");
        }
    }
}