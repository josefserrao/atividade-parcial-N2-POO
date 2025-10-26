import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao;

        do {
            System.out.println("\n===== MENU AGENDA =====");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Adicionar contato a uma pessoa");
            System.out.println("3 - Exibir todas as pessoas");
            System.out.println("4 - Exibir contatos de uma pessoa");
            System.out.println("5 - Exibir pessoas com email");
            System.out.println("6 - Buscar pessoa por email");
            System.out.println("7 - Buscar pessoa por telefone");
            System.out.println("9 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome da pessoa: ");
                    String nome = sc.nextLine();
                    agenda.adicionarPessoa(new Pessoa(nome));
                    System.out.println("Pessoa adicionada!");
                    break;

                case 2:
                    System.out.print("Nome da pessoa: ");
                    String nomePessoa = sc.nextLine();
                    System.out.print("Tipo de contato (telefone/email): ");
                    String tipo = sc.nextLine();
                    System.out.print("Valor do contato: ");
                    String valor = sc.nextLine();
                    agenda.addContato(nomePessoa, new Contato(tipo, valor));
                    break;

                case 3:
                    agenda.exibirTodasPessoas();
                    break;

                case 4:
                    System.out.print("Nome da pessoa: ");
                    String nomeBusca = sc.nextLine();
                    agenda.exibirContatosPessoa(nomeBusca);
                    break;

                case 5:
                    System.out.println("Pessoas com e-mail:");
                    agenda.exibirPessoasComEmail();
                    break;

                case 6:
                    System.out.print("Digite o e-mail: ");
                    String emailBusca = sc.nextLine();
                    agenda.recuperarPessoaPorEmail(emailBusca);
                    break;

                case 7:
                    System.out.print("Digite o telefone: ");
                    String telBusca = sc.nextLine();
                    agenda.recuperarPessoaPorTelefone(telBusca);
                    break;

                case 9:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 9);

        sc.close();
    }

}

