/**
 * Representa o produto Tablet, com preço fixo definido internamente.
 */
public class Tablet extends Produto {

    public Tablet() {
        super("Tablet", 899.50);
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + " (Tela de 10 polegadas)";
    }
}
