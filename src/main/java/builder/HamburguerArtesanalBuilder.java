package builder;

public class HamburguerArtesanalBuilder extends HamburguerBuilder {

    @Override
    public void adicionarPao() {
        hamburguer.setPao("Pão australiano");
    }

    @Override
    public void adicionarCarne() {
        hamburguer.setCarne("Blend artesanal");
    }

    @Override
    public void adicionarQueijo() {
        hamburguer.setQueijo(true);
    }

    @Override
    public void adicionarBacon() {
        hamburguer.setBacon(true);
    }

    @Override
    public void adicionarMolho() {
        hamburguer.setMolhoEspecial(true);
    }
}