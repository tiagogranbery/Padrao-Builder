package builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BuilderTest {

    @Test
    void deveConstruirHamburguerArtesanal() {

        HamburguerBuilder builder = new HamburguerArtesanalBuilder();

        builder.adicionarPao();
        builder.adicionarCarne();

        Hamburguer hamburguer = builder.getHamburguer();

        assertNotNull(hamburguer);
    }
}