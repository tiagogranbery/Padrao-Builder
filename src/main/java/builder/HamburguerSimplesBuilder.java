package builder;

public class HamburguerSimplesBuilder extends HamburguerBuilder {

    @Override
    public void adicionarPao() {
        hamburguer.setPao("Pão tradicional");
    }

    @Override
    public void adicionarCarne() {
        hamburguer.setCarne("Carne bovina");
    }

    @Override
    public void adicionarQueijo() {
        hamburguer.setQueijo(true);
    }

    @Override
    public void adicionarBacon() {
        hamburguer.setBacon(false);
    }

    @Override
    public void adicionarMolho() {
        hamburguer.setMolhoEspecial(false);
    }
}