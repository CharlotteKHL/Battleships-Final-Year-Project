import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.PegGrid;

public class TestPegGrid {

    @Test
    /*
     * Test1: Test can construct an instance of a PregGrid
     */
    void testConstructor(){
        PegGrid testGrid = new PegGrid();
        assertNotNull(testGrid);

    }

}
