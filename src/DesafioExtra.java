public class DesafioExtra {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   DESAFIO EXTRA: COMPARAÇÃO ENTRE LAÇOS EM JAVA   ");
        System.out.println("==================================================\n");

        System.out.println("--- 1. Exercício 2: Contagem Regressiva ---");

        System.out.println("[Versão com FOR]:");
        for (int i = 10; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\nFim da contagem");

        System.out.println("\n[Versão com WHILE]:");
        int contadorWhile = 10;
        while (contadorWhile >= 0) {
            System.out.print(contadorWhile + " ");
            contadorWhile--;
        }
        System.out.println("\nFim da contagem");

        System.out.println("\n>> Comparação Ex 2: A versão com 'for' é mais simples e limpa,");
        System.out.println("pois inicialização (i=10), condição (i>=0) e decremento (i--) ficam");
        System.out.println("centralizados no cabeçalho do laço, evitando esquecer o decremento.\n");

        System.out.println("--------------------------------------------------");
        System.out.println("--- 2. Exercício 7: Contador de Vendas ---");
        int quantidadeVendas = 8;
        double valorVenda = 50.0;

        System.out.println("[Versão com FOR]:");
        double totalFor = 0.0;
        for (int i = 0; i < quantidadeVendas; i++) {
            totalFor += valorVenda;
        }
        System.out.println("Total com FOR: R$ " + totalFor);

        System.out.println("\n[Versão com WHILE]:");
        double totalWhile = 0.0;
        int vendaAtual = 0;
        while (vendaAtual < quantidadeVendas) {
            totalWhile += valorVenda;
            vendaAtual++;
        }
        System.out.println("Total com WHILE: R$ " + totalWhile);

        System.out.println("\n>> Comparação Ex 7: Como sabemos exatamente quantas repetições");
        System.out.println("são necessárias (quantidadeVendas = 8), o 'for' é a escolha ideal.");
        System.out.println("No 'while', foi preciso criar uma variável auxiliar (vendaAtual) fora do escopo.\n");

        System.out.println("--------------------------------------------------");
        System.out.println("--- 3. Exercício 9: Tentativas de Login ---");

        System.out.println("[Versão com WHILE]:");
        int tentativasWhile = 0;
        while (tentativasWhile < 3) {
            System.out.println("Tentando fazer login... (Tentativa " + (tentativasWhile + 1) + ")");
            tentativasWhile++;
        }
        System.out.println("Número máximo de tentativas atingido");

        System.out.println("\n[Versão com DO-WHILE]:");
        int tentativasDoWhile = 0;
        do {
            System.out.println("Tentando fazer login... (Tentativa " + (tentativasDoWhile + 1) + ")");
            tentativasDoWhile++;
        } while (tentativasDoWhile < 3);
        System.out.println("Número máximo de tentativas atingido");

        System.out.println("\n>> Comparação Ex 9: O 'while' é ligeiramente superior para este caso");
        System.out.println("porque ele valida a condição antes de executar. Se a conta já estivesse");
        System.out.println("bloqueada (ex: tentativas = 3), o 'while' nem tentaria o login, enquanto");
        System.out.println("o 'do-while' executaria pelo menos uma vez indevidamente.");
    }
}
