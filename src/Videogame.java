/**
 * Representa o produto Videogame, com preço fixo definido internamente.
 */
public class Videogame extends Produto {

    public Videogame() {
        super("Videogame", 2499.00);
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes() + " (Console next-gen)";
    }
}
