import java.util.ArrayList;
import java.util.List;

public class Pessoa {
    private String nome;
    private List<Contato> contatos;

    public Pessoa(String nome) {
        this.nome = nome;
        this.contatos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void addContato(Contato c) {
        contatos.add(c);
    }

    // Retorna todos os contatos
    public Contato[] getContatos() {
        return contatos.toArray(new Contato[0]);
    }

    // Retorna apenas os contatos de um tipo específico
    public Contato[] getContatos(String tipo) {
        List<Contato> filtrados = new ArrayList<>();
        for (Contato c : contatos) {
            if (c.getTipo().equalsIgnoreCase(tipo)) {
                filtrados.add(c);
            }
        }
        return filtrados.toArray(new Contato[0]);
    }

    public boolean possuiEmail() {
        for (Contato c : contatos) {
            if (c.getTipo().equalsIgnoreCase("email")) return true;
        }
        return false;
    }

    public boolean possuiTelefone() {
        for (Contato c : contatos) {
            if (c.getTipo().equalsIgnoreCase("telefone")) return true;
        }
        return false;
    }

    public void exibirContatos() {
        System.out.println("\nNome: " + nome);
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado.");
        } else {
            for (Contato c : contatos) {
                System.out.println(" - " + c);
            }
        }
    }
}

