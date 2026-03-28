package exercicios;

import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int contador = 0;

        while (contador <= 5) {
            System.out.println("Contador: " + contador);
            contador++;
        }

        System.out.println("Fim do programa!");
        sc.close();
    }
}