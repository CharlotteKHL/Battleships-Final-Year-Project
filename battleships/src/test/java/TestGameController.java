import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;

public class TestGameController {
    AsciiGameView testView;
    GameModel testModel;
    GameController testController;

    @BeforeEach
    void setup() throws InvalidGridSizeException{
        testController = new GameController();
    }

    @Test
    /*
     * Test1: Test class existence and construction
     */
    void testConstructor() throws InvalidGridSizeException {
        assertNotNull(testController);
    }

    @Test
    /*
     * Test2: Test game setup
     */
    void testGameSetup() throws InvalidShipPlacementException, InvalidGridSizeException, InvalidGridSpaceException {
        testController.setup();
        
        assertNotNull(testController.getView());
        assertNotNull(testController.getModel());

        assertEquals(GameModel.class, testController.getModel().getClass());
        assertEquals(AsciiGameView.class, testController.getView().getClass());

        assertEquals(2, testController.getModel().getEnemyShipGrid().getShipNumber());

        int[][] grid = testController.getModel().getEnemyShipGrid().getGrid();
        assertEquals(2, grid[2][0]);
        assertEquals(2, grid[2][1]);
        assertEquals(2, grid[2][2]);
        assertEquals(1, grid[0][2]);
        assertEquals(1, grid[1][2]);
        assertEquals(0, grid[0][0]);
        assertEquals(0, grid[0][1]);
        assertEquals(0, grid[1][0]);
        assertEquals(0, grid[1][1]);

    }
}
