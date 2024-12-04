import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.PegGrid;
import battleships.game.PegType;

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

    @Test
    /*
     * Test5: Checking a peg on a new grid, should intialise all pegs to none
     */
    void testAddingPeg() throws InvalidGridSpaceException {
        PegGrid testGrid = new PegGrid();

        for (int i = 0; i < 10; i++) {
            for(int j = 'A'; j < 'J'; j++){
                assertEquals(PegType.NONE, testGrid.checkPeg("" + ((char)j) + i));
            }
        }

    }

    @Test
    /*
     * Test6: Test exception thrown when checkPeg is called with a gridSpace off the grid
     */
    void testInvalidGridCheck(){
        PegGrid testGrid = new PegGrid();
        InvalidGridSpaceException e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.checkPeg("N9"));
        assertEquals("This grid space is off the grid", e.getMessage());
        e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.checkPeg("A100"));
        assertEquals("This grid space is not the right length, keep it to 2 characters long, e.g. A1", e.getMessage());

        e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.checkPeg("-+"));
        assertEquals("This grid space includes invalid characters", e.getMessage());
        
    }

    @Test
    /*
     * Test7: Test adding pegs to a gridSpace
     */
    void testAddingPegs() throws InvalidGridSpaceException {
        PegGrid testGrid = new PegGrid();
        testGrid.addPeg(PegType.HIT, "A1");
        assertEquals(PegType.HIT, testGrid.checkPeg("A1"));

        testGrid.addPeg(PegType.MISS, "A9");
        assertEquals(PegType.MISS, testGrid.checkPeg("A9"));

    }

    @Test
    /*
     * Test8: Test adding pegs to invalid gridSpaces
     */
    void testAddingPegsOffGrid(){
        PegGrid testGrid = new PegGrid();
        InvalidGridSpaceException e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.addPeg(PegType.HIT, "N9"));
        assertEquals("This grid space is off the grid", e.getMessage());
        e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.addPeg(PegType.HIT, "A100"));
        assertEquals("This grid space is not the right length, keep it to 2 characters long, e.g. A1", e.getMessage());

        e = assertThrows(InvalidGridSpaceException.class, () -> testGrid.addPeg(PegType.HIT, "-+"));
        assertEquals("This grid space includes invalid characters", e.getMessage());
        
    }

}
