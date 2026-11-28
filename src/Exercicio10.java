import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                opcao = 3;
            }

            switch (opcao) {
                case 1 -> System.out.println(">> Opção: Cadastrar usuário\n");
                case 2 -> System.out.println(">> Opção: Listar usuários\n");
                case 3 -> System.out.println("Sistema encerrado");
                default -> System.out.println("Opção inválida! Escolha entre 1 e 3.\n");
            }
        } while (opcao != 3);

        scanner.close();
    }
}
