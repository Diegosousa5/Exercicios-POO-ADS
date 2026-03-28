package exercicios;

import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("DIGITE UM NÚMERO PARA SABER SE É MÚLTIPLO DE 3 E 5: ");
        double num = sc.nextDouble();

        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println(num + " É múltiplo de 3 e 5 ");
        } else if (num % 5 == 0) {
            System.out.println(num + " É múltiplo de 5 ");
        } else if (num % 3 == 0) {
            System.out.println(num + " É múltiplo de 3 ");
        } else {
            System.out.println(num + " Caso contrário ");
        }
    }
}