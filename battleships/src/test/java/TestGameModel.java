import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;

public class TestGameModel {

    @Test
    /*
     * Test1: Test class initialisation
     */
    void testConstructor(){
        GameModel testModel = new GameModel();
        assertNotNull(testModel);
    }

    @Test
    /*
     * Test2: Test initialisation with size parameter
     */
    void testSizeConstructor() throws InvalidGridSizeException{
        GameModel testModel = new GameModel(6);
        assertEquals(6, testModel.getSize());

        testModel = new GameModel(4);
        assertEquals(4, testModel.getSize());

    }

    @Test
    /*
     * Test3: Test invalid size input
     */
    void testInvalidGridSize() throws InvalidGridSizeException {
        InvalidGridSizeException e = assertThrows(InvalidGridSizeException.class, () -> new GameModel(-1));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());
        
        e = assertThrows(InvalidGridSizeException.class, () -> new GameModel(2));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

        e = assertThrows(InvalidGridSizeException.class, () -> new GameModel(100));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

    }
   

}
