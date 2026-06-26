import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Loja com 5 tipos de produtos, permitindo que o cliente compre quantos
 * produtos quiser, na quantidade que desejar, antes de finalizar a compra.
 *
 * Demonstra Herança (Produto -> Televisao, Radio, Videogame, Tablet, Celular)
 * e Polimorfismo (cada subclasse sobrescreve exibirDetalhes()).
 */
public class Loja {

    // Quantidade fixa de tipos de produtos no catálogo
    private static final int QUANTIDADE_TIPOS_PRODUTO = 5;

    // Catálogo da loja: vetor de Produto (elemento final, definido uma única vez)
    private static final Produto[] CATALOGO = new Produto[QUANTIDADE_TIPOS_PRODUTO];

    // Vetor de compras do cliente, do tipo Produto (cresce dinamicamente)
    private static Produto[] carrinho = new Produto[10];
    private static int quantidadeNoCarrinho = 0;

    private static Scanner scanner;

    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        inicializarCatalogo();

        // 3. Dá boas vindas ao cliente ao rodar o programa
        System.out.println("===== Bem-vindo(a) à nossa loja! =====");
        System.out.println("Confira nosso catálogo de produtos:\n");
        exibirCatalogo();

        boolean continuarComprando = true;

        // 4. Permite ao usuário comprar quantos produtos quiser, na quantidade que desejar
        while (continuarComprando) {
            System.out.println("\n----------------------------------");
            System.out.println("1 - Comprar um produto");
            System.out.println("2 - Finalizar compra");
            System.out.print("Escolha uma opção: ");

            int opcaoMenu = lerInteiro();

            switch (opcaoMenu) {
                case 1:
                    comprarProduto();
                    break;
                case 2:
                    continuarComprando = false;
                    break;
                default:
                    // 6. Tratamento de entrada inválida
                    System.out.println("Opção inválida! Digite 1 ou 2.");
            }
        }

        // 5, 7 e 8. Finaliza a compra, exibindo os produtos comprados e o preço final
        finalizarCompra();

        scanner.close();
    }

    // Cria os 5 tipos de produto do catálogo, usando as subclasses de Produto
    private static void inicializarCatalogo() {
        CATALOGO[0] = new Televisao();
        CATALOGO[1] = new Radio();
        CATALOGO[2] = new Videogame();
        CATALOGO[3] = new Tablet();
        CATALOGO[4] = new Celular();
    }

    // Exibe o catálogo de produtos disponíveis, numerados para escolha do usuário
    private static void exibirCatalogo() {
        for (int i = 0; i < CATALOGO.length; i++) {
            // Usa exibirDetalhes() de forma polimórfica: cada subclasse
            // pode exibir seus detalhes de um jeito diferente
            System.out.println((i + 1) + " - " + CATALOGO[i].exibirDetalhes());
        }
    }

    // Permite ao usuário escolher um produto do catálogo e a quantidade desejada
    private static void comprarProduto() {

        exibirCatalogo();
        System.out.print("Digite o número do produto que deseja comprar: ");
        int numeroProduto = lerInteiro();

        // 6. Trata entrada inválida: número de produto fora do catálogo
        if (numeroProduto < 1 || numeroProduto > CATALOGO.length) {
            System.out.println("Produto inválido! Não existe produto com esse número.");
            return;
        }

        Produto produtoEscolhido = CATALOGO[numeroProduto - 1];

        System.out.print("Quantas unidades de \"" + produtoEscolhido.getNome() + "\" deseja comprar? ");
        int quantidade = lerInteiro();

        // 6. Trata entrada inválida: quantidade inválida
        if (quantidade < 1) {
            System.out.println("Quantidade inválida! Digite um número maior que zero.");
            return;
        }

        // Adiciona o produto ao carrinho, uma vez para cada unidade comprada
        for (int i = 0; i < quantidade; i++) {
            adicionarAoCarrinho(produtoEscolhido);
        }

        System.out.println(quantidade + "x \"" + produtoEscolhido.getNome() + "\" adicionado(s) ao carrinho.");
    }

    // Adiciona um produto ao carrinho, redimensionando o vetor se necessário
    private static void adicionarAoCarrinho(Produto produto) {

        // Se o vetor estiver cheio, dobra sua capacidade (vetor dinâmico manual)
        if (quantidadeNoCarrinho == carrinho.length) {
            Produto[] carrinhoMaior = new Produto[carrinho.length * 2];

            for (int i = 0; i < carrinho.length; i++) {
                carrinhoMaior[i] = carrinho[i];
            }

            carrinho = carrinhoMaior;
        }

        carrinho[quantidadeNoCarrinho] = produto;
        quantidadeNoCarrinho++;
    }

    // 7 e 8. Exibe a lista de produtos comprados (com quantidade) e o preço final
    private static void finalizarCompra() {

        System.out.println("\n===== Resumo da compra =====");

        if (quantidadeNoCarrinho == 0) {
            System.out.println("Nenhum produto foi adicionado ao carrinho.");
            return;
        }

        // Conta quantas unidades de cada tipo de produto foram compradas
        int[] quantidadesPorProduto = new int[CATALOGO.length];

        for (int i = 0; i < quantidadeNoCarrinho; i++) {
            for (int j = 0; j < CATALOGO.length; j++) {
                if (carrinho[i] == CATALOGO[j]) {
                    quantidadesPorProduto[j]++;
                }
            }
        }

        double precoFinal = 0;

        // Exibe a lista de produtos comprados com a quantidade de cada um
        for (int j = 0; j < CATALOGO.length; j++) {
            if (quantidadesPorProduto[j] > 0) {
                Produto produto = CATALOGO[j];
                double subtotal = produto.getPreco() * quantidadesPorProduto[j];
                precoFinal += subtotal;

                System.out.println(quantidadesPorProduto[j] + "x " + produto.getNome()
                        + " - Subtotal: R$ " + String.format("%.2f", subtotal));
            }
        }

        System.out.println("\nPreço final da compra: R$ " + String.format("%.2f", precoFinal));
        System.out.println("\nObrigado pela compra! Até a próxima.");
    }

    // Método auxiliar: lê uma linha e converte para int, tratando entradas não numéricas
    private static int lerInteiro() {
        while (true) {
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida! Por favor, digite um número: ");
            }
        }
    }
}
