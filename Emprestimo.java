public class Emprestimo {
    private Livro livro;
    private Leitor leitor;
    private int diasEmprestimo;
    private int  diasAtraso;

    public Emprestimo(Livro livro, Leitor leitor, int diasEmprestimo, int diasAtraso) {
        this.livro = livro;
        this.leitor = leitor;
        this.diasEmprestimo = diasEmprestimo;
        this.diasAtraso = diasAtraso;
    }

    public double calcularMulta() {
        if (diasAtraso == 0) {
            return 0.0; // Multa de R$0,0 para devolução no prazo
        }
        else {
            return diasAtraso * 2.50; // Multa de R$2,50 por dia de atraso
        }
    }

    public double calcularTaxaCadastro() {
       if (diasEmprestimo > 14) {
            return 5.0; // Taxa de R$5,0 para empréstimos superiores a 14 dias
        }
        else {
            return 2.0; // Sem taxa para empréstimos de até 14 dias
        }
    }

    public double calcularDesconto() {
        if (leitor.getNumeroCarteirinha() % 2 == 0) {
            return 3.0; // Desconto de R$3,0 para leitores com número de carteirinha par
        }
        else {
            return 0.0; // Sem desconto para leitores com número de carteirinha ímpar
        }
    }

    public double calcularValorTotal() {
        double valorFinal = calcularMulta() + calcularTaxaCadastro() - calcularDesconto();
        if (valorFinal < 0) {
            valorFinal = 0.0; // Garantir que o valor total não seja negativo
        }
        return valorFinal;
    }

    public void exibirComprovante() {

        String separador = " ";
        for (int i = 0; i < 40; i++) {
            separador = separador + "=";
        }

        System.out.println(separador);
        System.out.println("    Comprovante de Empréstimo");
        System.out.println(separador);

        System.out.println();
        System.out.println("Leitor: " + leitor.getNomeMaiusculo());
        System.out.println("Primeiro Nome: " + leitor.getPrimeiroNome());
        System.out.println("Número da Carteirinha: " + leitor.getNumeroCarteirinha());

        System.out.println();
        System.out.println("Livro: " + livro.getTituloAbreviado());
        System.out.println("Autor: " + livro.getAutorSobrenome());

        System.out.println();
        System.out.println("Dias de Empréstimo: " + diasEmprestimo);
        System.out.println("Dias de Atraso: " + diasAtraso);

        System.out.println();
        System.out.printf("Multa por Atraso: R$%.2f%n", calcularMulta());
        System.out.printf("Taxa de Cadastro: R$%.2f%n", calcularTaxaCadastro());
        System.out.printf("Desconto:        R$%.2f%n", calcularDesconto());
        System.out.println("              -----------------------------");
        System.out.printf("Valor Total:         R$%.2f%n", calcularValorTotal());

        System.out.println();
        System.out.println(separador);
    }

}