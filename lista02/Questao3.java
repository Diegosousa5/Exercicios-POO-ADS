package lista02;

public class Questao3 {
    private int codigo;
    private String nome;
    private double preco;
    private int estoque;

    public Questao3(int c, String n, double p, int e) {
        this.codigo = c;
        this.nome = n;
        setPreco(p); // Valida o preço no início
        this.estoque = e;
    }

    // Getters para todos
    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    // Setter com trava de segurança (Integridade)
    public void setPreco(double p) {
        this.preco = (p >= 0) ? p : 0;
    }

    public void exibirInfo() {
        System.out.println(nome + " - R$ " + preco);
    }

    public static void main(String[] args) {
        Questao3 p = new Questao3(1, "Mouse", 50.0, 10);
        p.setPreco(-20); // Vai virar 0 por causa da trava
        p.exibirInfo();
    }
}