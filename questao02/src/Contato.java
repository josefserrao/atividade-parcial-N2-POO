public class Contato {
    private String tipo;  // "telefone" ou "email"
    private String valor;

    public Contato(String tipo, String valor) {
        this.tipo = tipo.toLowerCase();
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return tipo + ": " + valor;
    }
}

