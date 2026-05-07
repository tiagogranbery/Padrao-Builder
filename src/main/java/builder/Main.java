package builder;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== BUILDER HAMBURGUERIA ===");

        HamburguerBuilder simples = new HamburguerSimplesBuilder();

        simples.adicionarPao();
        simples.adicionarCarne();
        simples.adicionarQueijo();
        simples.adicionarBacon();
        simples.adicionarMolho();

        System.out.println("\nHamburguer Simples:");
        System.out.println(simples.getHamburguer());

        HamburguerBuilder artesanal = new HamburguerArtesanalBuilder();

        artesanal.adicionarPao();
        artesanal.adicionarCarne();
        artesanal.adicionarQueijo();
        artesanal.adicionarBacon();
        artesanal.adicionarMolho();

        System.out.println("\nHamburguer Artesanal:");
        System.out.println(artesanal.getHamburguer());
    }
}