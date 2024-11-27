import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;

public class TestAsciiGameView {

    @Test
    /*
     * Test1 : Test constructor
     */
    void testConstructor() {
        AsciiGameView testView = new AsciiGameView();
        assertNotNull(testView);
    }

}
