import static org.junit.jupiter.api.Assertions.assertEquals;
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

    @Test
    /*
     * Test2: Test constructing a PegGrid while specifying size
     */
    void testSizeConstructor(){
        PegGrid testGrid = new PegGrid(5);
        assertNotNull(testGrid);
        assertEquals(5, testGrid.getSize());

        testGrid = new PegGrid(3);
        assertEquals(3, testGrid.getSize());

    }

}
