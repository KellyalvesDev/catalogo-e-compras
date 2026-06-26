/**
 * Classe abstrata que representa um Produto genérico da loja.
 *
 * Serve como base para herança: cada tipo específico de produto
 * (Televisao, Radio, Videogame, Tablet, Celular) estende essa classe.
 */
public abstract class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    /**
     * Método que exibe os detalhes do produto.
     * Cada subclasse pode sobrescrever esse método para personalizar
     * a exibição (polimorfismo), mas já existe uma implementação padrão aqui.
     */
    public String exibirDetalhes() {
        return nome + " - R$ " + String.format("%.2f", preco);
    }

    @Override
    public String toString() {
        return exibirDetalhes();
    }
}
