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

}
