package exercicios;

import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o valor de um produto (ex: 50,75):");

        double preco = leitor.nextDouble();
        System.out.printf("O valor formatado e: R$ %.2f %n", preco);

        leitor.close();
    }
}