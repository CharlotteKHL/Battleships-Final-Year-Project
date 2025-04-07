
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.RepeatedTest;

import battleships.game.GUIView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.PegGrid;
import battleships.game.PegType;
import javafx.scene.control.ToggleButton;

public class TestConcurrentController {

    private GameController controller;

    /**
     * Test 1: Testing for correctness of the GUI setup
     */
    @RepeatedTest(1)
    void testGUISetup() throws InvalidGridSizeException {
        GUIView view1 = new GUIView();
        GUIView view2 = new GUIView();
        GameModel model1 = new GameModel(3);
        GameModel model2 = new GameModel(3);

        controller = new GameController();

        int ships1[][] = {{0,0,1}, {2,0,1}};
        view1.setPlayerShips(ships1);

        int ships2[][] = {{2,0,1}, {0,0,1}};
        view2.setPlayerShips(ships2);

        controller.addModel(model1);
        controller.addModel(model2);

        controller.addView(view1);
        controller.addView(view2);

        Thread thread1 = new Thread(controller, "0");
        Thread thread2 = new Thread(controller, "1");

        thread2.start();
        thread1.start();

        while(thread1.isAlive() || thread2.isAlive()){}

        assertEquals("A0", model1.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("C0", model1.getPlayerShipGrid().getShips().get(1).getStart());

        assertEquals("C0", model2.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("A0", model2.getPlayerShipGrid().getShips().get(1).getStart());
    }

    /**
     * Test 2: Testing for the correctness of the rounds
     */
    @RepeatedTest(1)
    void testRound() throws InvalidGridSizeException, InvalidGridSpaceException {
        GUIView view1 = new GUIView();
        GUIView view2 = new GUIView();
        GameModel model1 = new GameModel(3);
        GameModel model2 = new GameModel(3);

        controller = new GameController();

        int ships1[][] = {{0,0,1}, {2,0,1}};
        view1.setPlayerShips(ships1);

        int ships2[][] = {{2,0,1}, {0,0,1}};
        view2.setPlayerShips(ships2);

        controller.addModel(model1);
        controller.addModel(model2);

        controller.addView(view1);
        controller.addView(view2);

        Thread thread1 = new Thread(controller, "0");
        Thread thread2 = new Thread(controller, "1");

        thread2.start();
        thread1.start();

        while(thread1.isAlive() || thread2.isAlive()){}

        assertEquals("A0", model1.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("C0", model1.getPlayerShipGrid().getShips().get(1).getStart());

        assertEquals("C0", model2.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("A0", model2.getPlayerShipGrid().getShips().get(1).getStart());
        
        GUIView.getInstance();
        
        ToggleButton move1 = new ToggleButton();

        move1.setId("A0");

        view1.setCurrentMove(move1);
        view2.setCurrentMove(move1);

        thread1 = new Thread(controller, "0");
        thread2 = new Thread(controller, "1");

        thread1.start();
        thread2.start();

        while(thread1.isAlive() || thread2.isAlive()){}
        
        view1.addRound();
        view2.addRound();

        PegGrid expectedRound1 = new PegGrid(3);
        expectedRound1.addPeg(PegType.HIT, "A0");

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound1.getGrid()[i][j], model1.getEnemyPegGrid().getGrid()[i][j]);
            }
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound1.getGrid()[i][j], model2.getEnemyPegGrid().getGrid()[i][j]);
            }
        }

        move1.setId("B0");

        thread1 = new Thread(controller, "0");

        thread1.start();

        while(thread1.isAlive()){}

        view1.addRound();

        ToggleButton move2 = new ToggleButton();
        move2.setId("C0");
        move1.setId("A2");

        thread1 = new Thread(controller, "0");
        thread2 = new Thread(controller, "1");

        thread1.start();
        thread2.start();

        while(thread1.isAlive() || thread2.isAlive()){}
        
        view1.addRound();
        view2.addRound();

        PegGrid expectedRound2 = new PegGrid(3);
        expectedRound1.addPeg(PegType.MISS, "B0");
        expectedRound1.addPeg(PegType.HIT, "C0");
        expectedRound2.addPeg(PegType.HIT, "A0");
        expectedRound2.addPeg(PegType.MISS, "B0");



        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound1.getGrid()[i][j], model1.getEnemyPegGrid().getGrid()[i][j]);
                System.err.println("i: " + i + " j: " + j + " peg: " + model1.getEnemyPegGrid().getGrid()[i][j]);
            }
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound2.getGrid()[i][j], model2.getEnemyPegGrid().getGrid()[i][j], i + "" + j +"");
            }
        }
    }

      /**
     * Test 3: Testing for the correctness of the winner
     */
    @RepeatedTest(1)
    void testWinner() throws InvalidGridSizeException, InvalidGridSpaceException {
        GUIView view1 = new GUIView();
        GUIView view2 = new GUIView();
        GameModel model1 = new GameModel(3);
        GameModel model2 = new GameModel(3);

        controller = new GameController();

        int ships1[][] = {{0,1,0}, {0,0,0}};
        view1.setPlayerShips(ships1);

        int ships2[][] = {{2,0,1}, {0,0,1}};
        view2.setPlayerShips(ships2);

        controller.addModel(model1);
        controller.addModel(model2);

        controller.addView(view1);
        controller.addView(view2);

        Thread thread1 = new Thread(controller, "0");
        Thread thread2 = new Thread(controller, "1");

        thread2.start();
        thread1.start();

        while(thread1.isAlive() || thread2.isAlive()){}

        assertEquals("A1", model1.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("A0", model1.getPlayerShipGrid().getShips().get(1).getStart());

        assertEquals("C0", model2.getPlayerShipGrid().getShips().get(0).getStart());
        assertEquals("A0", model2.getPlayerShipGrid().getShips().get(1).getStart());
        
        GUIView.getInstance();
        
        ToggleButton move1 = new ToggleButton();

        move1.setId("A0");

        view1.setCurrentMove(move1);
        view2.setCurrentMove(move1);

        thread1 = new Thread(controller, "0");
        thread2 = new Thread(controller, "1");

        thread1.start();
        thread2.start();

        while(thread1.isAlive() || thread2.isAlive()){}
        
        view1.addRound();
        view2.addRound();

        PegGrid expectedRound1 = new PegGrid(3);
        expectedRound1.addPeg(PegType.HIT, "A0");

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound1.getGrid()[i][j], model1.getEnemyPegGrid().getGrid()[i][j]);
            }
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                assertEquals(expectedRound1.getGrid()[i][j], model2.getEnemyPegGrid().getGrid()[i][j]);
            }
        }

        move1.setId("C0");

        thread1 = new Thread(controller, "0");

        thread1.start();

        while(thread1.isAlive()){}

        view1.addRound();

        ToggleButton move2 = new ToggleButton();
        move2.setId("C0");
        move1.setId("A2");

        thread1 = new Thread(controller, "0");
        thread2 = new Thread(controller, "1");

        thread1.start();
        thread2.start();

        while(thread1.isAlive() || thread2.isAlive()){}
        
        view1.addRound();
        view2.addRound();

        PegGrid expectedRound2 = new PegGrid(3);
        expectedRound1.addPeg(PegType.HIT, "B0");
        expectedRound1.addPeg(PegType.HIT, "C0");
        expectedRound2.addPeg(PegType.HIT, "A0");
        expectedRound2.addPeg(PegType.MISS, "B0");

        move1.setId("C2");
        thread1 = new Thread(controller, "0");
        thread1.start();
        while(thread1.isAlive()){}
        view1.addRound();

        move1.setId("B1");
        move2.setId("B1");
        thread1 = new Thread(controller, "0");
        thread2 = new Thread(controller, "1");

        thread2.start();
        thread1.start();

        while(thread1.isAlive() || thread2.isAlive()){}

        view1.addRound();
        view2.addRound();

        assertEquals("None", controller.getModels().get(1).checkWinner());
        assertEquals("Enemy", controller.getModels().get(0).checkWinner());
        
    }

}
