/**
 * Representa o produto Televisão, com preço fixo definido internamente.
 */
public class Televisao extends Produto {

    public Televisao() {
        super("Televisão", 1899.90);
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + " (Smart TV 50 polegadas)";
    }
}
