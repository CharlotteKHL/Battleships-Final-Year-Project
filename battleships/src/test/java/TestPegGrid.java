import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import battleships.game.InvalidGridSizeException;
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
    void testSizeConstructor() throws InvalidGridSizeException{
        PegGrid testGrid = new PegGrid(5);
        assertNotNull(testGrid);
        assertEquals(5, testGrid.getSize());

        testGrid = new PegGrid(3);
        assertEquals(3, testGrid.getSize());

    }

    @Test
    /*
     * Test3: Invalid grid sizes (anything below 3 or above 10)
     */
    void testInvalidGridSize(){
        InvalidGridSizeException e = assertThrows(InvalidGridSizeException.class, () -> new PegGrid(-1));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

        e = assertThrows(InvalidGridSizeException.class, () -> new PegGrid(300));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

        e = assertThrows(InvalidGridSizeException.class, () -> new PegGrid(2));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

        e = assertThrows(InvalidGridSizeException.class, () -> new PegGrid(11));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

    }

    @Test
    /*
     * Test4: Test default constructor set default size to 10
     */
    void testDefaultConstructorSize(){
        PegGrid testGrid = new PegGrid();
        assertEquals(10, testGrid.getSize());
    }

}
