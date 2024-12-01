import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;

public class TestGameController {

    @Test
    /*
     * Test1: Test class existence and construction
     */
    void testConstructor() throws InvalidGridSizeException {
        AsciiGameView testView = new AsciiGameView();
        GameModel testModel = new GameModel();
        GameController testController = new GameController(testView, testModel);
        assertNotNull(testController);
    }
}
