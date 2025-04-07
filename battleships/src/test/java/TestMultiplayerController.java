import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.GameController;
import battleships.game.InvalidGridSizeException;

public class TestMultiplayerController {

    private GameController controller;

    /**
     * Test 1: Testing for setting of enemy controller
     */
    @Test
    void testMultiplayerSetup() throws InvalidGridSizeException {
        GameController player1 = new GameController();
        GameController player2 = new GameController();

        player1.setEnemy(player2);
        player2.setEnemy(player1);

        assertEquals(player1, player2.getEnemy());
        assertEquals(player2, player1.getEnemy());
        assertNotNull(player1.getModel());
        assertNotNull(player2.getModel());

    }
}
