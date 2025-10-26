import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Pessoa> pessoas;

    public Agenda() {
        pessoas = new ArrayList<>();
    }

    public void adicionarPessoa(Pessoa p) {
        pessoas.add(p);
    }

    public Pessoa buscarPessoa(String nome) {
        for (Pessoa p : pessoas) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public void addContato(String nome, Contato c) {
        Pessoa p = buscarPessoa(nome);
        if (p != null) {
            p.addContato(c);
        } else {
            System.out.println("Pessoa não encontrada na agenda.");
        }
    }

    public void exibirTodasPessoas() {
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            for (Pessoa p : pessoas) {
                p.exibirContatos();
            }
        }
    }

    public void exibirContatosPessoa(String nome) {
        Pessoa p = buscarPessoa(nome);
        if (p != null) {
            p.exibirContatos();
        } else {
            System.out.println("Pessoa não encontrada.");
        }
    }

    public void exibirPessoasComEmail() {
        for (Pessoa p : pessoas) {
            if (p.possuiEmail()) {
                System.out.println(p.getNome());
            }
        }
    }

    public void recuperarPessoaPorEmail(String email) {
        System.out.println("Pessoas com o e-mail \"" + email + "\":");
        for (Pessoa p : pessoas) {
            for (Contato c : p.getContatos("email")) {
                if (c.getValor().equalsIgnoreCase(email)) {
                    System.out.println("- " + p.getNome());
                }
            }
        }
    }

    public void recuperarPessoaPorTelefone(String telefone) {
        System.out.println("Pessoas com o telefone \"" + telefone + "\":");
        for (Pessoa p : pessoas) {
            for (Contato c : p.getContatos("telefone")) {
                if (c.getValor().equalsIgnoreCase(telefone)) {
                    System.out.println("- " + p.getNome());
                }
            }
        }
    }
}

