import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.GUIView;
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

    /**
     * Test2: Test setup of ships correctness
     */
    @Test
    void testShipSetup() throws InvalidGridSizeException {
        GameController player1 = new GameController();
        GameController player2 = new GameController();
        GUIView view1 = new GUIView();
        GUIView view2 = new GUIView();

        player1.setGUIView(view1);
        player2.setGUIView(view2);

        player1.setEnemy(player2);
        player2.setEnemy(player1);
        player1.setMultiplayer(true);
        player2.setMultiplayer(true);

        int ships1[][] = {{0,0,1}, {2,0,1}};
        int ships2[][] = {{2,0,1}, {0,0,1}};

        view1.setPlayerShips(ships1);
        view2.setPlayerShips(ships2);

        Thread setup1 = new Thread(player1);
        Thread setup2 = new Thread(player2);

        player1.playerGUISetup();
        player2.playerGUISetup();

        assertEquals(player1, player2.getEnemy());
        assertEquals(player2, player1.getEnemy());
        assertNotNull(player1.getModel());
        assertNotNull(player2.getModel());

        setup1.start();
        setup2.start();

        while(setup1.isAlive() || setup2.isAlive()){}

        assertEquals("A0", player1.getModel().getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("C0", player1.getModel().getPlayerShipGrid().getShips().get(1).getStart());

        assertEquals("C0", player2.getModel().getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("A0", player2.getModel().getPlayerShipGrid().getShips().get(1).getStart());

        assertEquals(2, player1.getModel().getEnemyShipGrid().getShipNumber());
        assertEquals(2, player2.getModel().getEnemyShipGrid().getShipNumber());

        assertEquals("C0", player1.getModel().getEnemyShipGrid().getShips().get(0).getStart());
        assertEquals("A0", player1.getModel().getEnemyShipGrid().getShips().get(1).getStart());

        assertEquals("A0", player2.getModel().getEnemyShipGrid().getShips().get(0).getStart());
        assertEquals("C0", player2.getModel().getEnemyShipGrid().getShips().get(1).getStart());
    }
}
