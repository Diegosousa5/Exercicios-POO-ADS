package lista02;

public class Questao2 {
    // a) Atributos básicos:
    private String titulo;
    private boolean disponivel = true;

    // b) Abstração: Ignora o físico e foca no funcional (título/status).

    public Questao2(String titulo) {
        this.titulo = titulo;
    }

    // c) 3 Métodos essenciais:
    public void emprestar() { disponivel = false; }
    public void devolver() { disponivel = true; }
    public void status() { System.out.println(titulo + " disp: " + disponivel); }

    public static void main(String[] args) {
        Questao2 livro = new Questao2("Java");
        livro.status();
        livro.emprestar();
        livro.status();
    }
}