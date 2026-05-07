package builder;

public abstract class HamburguerBuilder {

    protected Hamburguer hamburguer;

    public HamburguerBuilder() {
        hamburguer = new Hamburguer();
    }

    public abstract void adicionarPao();
    public abstract void adicionarCarne();
    public abstract void adicionarQueijo();
    public abstract void adicionarBacon();
    public abstract void adicionarMolho();

    public Hamburguer getHamburguer() {
        return hamburguer;
    }
}