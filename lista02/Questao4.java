package lista02;
import java.util.Scanner;

class ContaCorrente {
    private int numero;
    private String titular;
    private float saldo = 0;

    public ContaCorrente(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }

    public void sacar(float valor) {
        if (valor > 0 && valor <= 10000 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado!");
        } else {
            System.out.println("Saque inválido ou acima do limite/saldo.");
        }
    }

    public void depositar(float valor) {
        if (valor > 0 && valor <= 10000) {
            saldo += valor;
            System.out.println("Depósito realizado!");
        } else {
            System.out.println("Valor inválido ou acima de 10.000.");
        }
    }

    public float consultarSaldo() { return saldo; }
}

public class Questao4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Número da conta: ");
        int n = teclado.nextInt();
        teclado.nextLine(); // Limpa o buffer
        System.out.print("Titular: ");
        String t = teclado.nextLine();

        ContaCorrente conta = new ContaCorrente(n, t);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n1-Sacar | 2-Depositar | 3-Saldo | 4-Sair");
            opcao = teclado.nextInt();

            if (opcao == 1) {
                System.out.print("Valor saque: ");
                conta.sacar(teclado.nextFloat());
            } else if (opcao == 2) {
                System.out.print("Valor depósito: ");
                conta.depositar(teclado.nextFloat());
            } else if (opcao == 3) {
                System.out.println("Saldo atual: R$ " + conta.consultarSaldo());
            }
        }
        System.out.println("Programa encerrado.");
        teclado.close();
    }
}