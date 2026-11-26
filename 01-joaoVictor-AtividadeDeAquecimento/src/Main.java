import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("== BIBLIOTECA VIRTUAL ==");
        System.out.println("1 - CADASTRAR LEITOR");
        System.out.println("2 - VER LIVROS DISPONIVEIS");
        System.out.println("3 - SAIR");

        int opcao = input.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Iniciando seu cadastro...");

                System.out.println("Qual seu nome?");
                input.nextLine();
                String nome = input.nextLine();

                System.out.println("Qual sua idade?");
                int idade = input.nextInt();

                System.out.println("Qual seu CPF?");
                String cpf = input.next();

                Leitor leitor = new Leitor(nome, idade, cpf);

                System.out.println("\nCADASTRADO COM SUCESSO!");
                System.out.println("Nome: " + leitor.nome);
                System.out.println("Idade: " + leitor.idade);
                System.out.println("CPF: " + leitor.cpf);
                break;

            case 2:
                System.out.println("Livros disponíveis:");
                System.out.println("Dom Casmurro");
                System.out.println("O Pequeno Príncipe");
                System.out.println("Harry Potter");
                System.out.println("A Culpa é das Estrelas");
                System.out.println("O Hobbit");
                break;

            case 3:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Número incorreto!");
        }


    }
}