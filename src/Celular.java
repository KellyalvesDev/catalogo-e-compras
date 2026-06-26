/**
 * Representa o produto Celular, com preço fixo definido internamente.
 */
public class Celular extends Produto {

    public Celular() {
        super("Celular", 1599.00);
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + " (Smartphone 128GB)";
    }
}
