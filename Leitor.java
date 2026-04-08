public class Leitor {
    private String nomeCompleto;
    private int numeroCarteirinha;

    public Leitor(String nomeCompleto, int numeroCarteirinha) {
        this.nomeCompleto = nomeCompleto;
        this.numeroCarteirinha = numeroCarteirinha;
    }

    public String getPrimeiroNome() {
        int primeiroEspaco = nomeCompleto.indexOf(' ');
        if (primeiroEspaco != -1) {
            return nomeCompleto.substring(0, primeiroEspaco);
        }
        return nomeCompleto;
    }

    public String getNomeMaiusculo() {
        return nomeCompleto.toUpperCase();
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public int getNumeroCarteirinha() {
        return numeroCarteirinha;
    }
}