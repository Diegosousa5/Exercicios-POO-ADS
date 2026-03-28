package exercicios;

import java.util.Scanner;

public class Questao3{
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um numero inteiro positivo:");
        int n = leitor.nextInt();

        System.out.println("Numeros primos entre 2 e " + n + ":");

        for (int i = 2; i <= n; i++) {

            int totalDivisores = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    totalDivisores++;
                }
            }

            if (totalDivisores == 2) {
                System.out.print(i + " ");
            }
        }

        leitor.close();
    }
}