/**
 * Representa o produto Rádio, com preço fixo definido internamente.
 */
public class Radio extends Produto {

    public Radio() {
        super("Rádio", 149.90);
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + " (Rádio FM/AM portátil)";
    }
}
