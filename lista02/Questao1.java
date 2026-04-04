package lista02;

public class Questao1 {
    private double preco;

    // SETTER: A regra de segurança
    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco; // Se estiver certo, salva
        } else {
            System.out.println("Erro: Preço negativo não permitido!");
            this.preco = 0;
        }
    }

    // GETTER: A permissão para ver o dado
    public double getPreco() {
        return preco;
    }

    public static void main(String[] args) {
        Questao1 teste = new Questao1();

        teste.setPreco(150.0);
        System.out.println("Preço definido: " + teste.getPreco());

        System.out.println("\nTentando colocar preco -50...");
        teste.setPreco(-50.0);
        System.out.println("Preço final após validação: " + teste.getPreco());
    }
}