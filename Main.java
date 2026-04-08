public class Main {
    public static void main(String[] args) {

    Livro livro = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 423);

    Leitor leitor = new Leitor("Mariana Silva", 12345);

    Emprestimo emprestimo = new Emprestimo(livro, leitor, 16, 3);

    emprestimo.exibirComprovante();

    }
}