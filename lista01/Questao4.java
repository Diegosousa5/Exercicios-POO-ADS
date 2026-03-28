package exercicios;

import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Digite o " + (i + 1) + "º numero (entre 1 e 30):");
            numeros[i] = leitor.nextInt();

            if (numeros[i] < 1 || numeros[i] > 30) {
                System.out.println("Aviso: O numero deve estar entre 1 e 30!");
            }
        }

        System.out.println("\n Grafico de Barras ");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < numeros[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        leitor.close();
    }
}