public class Livro {
    private String titulo;
    private String autor;
    private int numeroPaginas;

    public Livro(String titulo, String autor, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public String getTituloAbreviado() {
        if (titulo.length() > 10) {
            return titulo.substring(0, 18) + "...";
        }
        return titulo;
    }

    public String getAutorSobrenome() {
        int ultimoEspaco = autor.lastIndexOf(' ');
        if (ultimoEspaco != -1) {
            return autor.substring(ultimoEspaco + 1);
        }
        return autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }
}