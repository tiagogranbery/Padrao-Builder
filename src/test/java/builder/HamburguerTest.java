package builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HamburguerTest {

    @Test
    void deveCriarHamburguer() {

        Hamburguer hamburguer = new Hamburguer();

        hamburguer.setPao("Tradicional");

        assertNotNull(hamburguer);
    }
}