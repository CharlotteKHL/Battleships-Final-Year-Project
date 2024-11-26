import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.GameModel;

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
    void testSizeConstructor(){
        GameModel testModel = new GameModel(6);
        assertEquals(6, testModel.getSize());

        testModel = new GameModel(4);
        assertEquals(4, testModel.getSize());

    }

}
