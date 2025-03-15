import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.GUIView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;
import battleships.game.Orientation;
import battleships.game.Ship;
import battleships.game.ShipGrid;
import battleships.game.ShipType;
import javafx.scene.control.ToggleButton;


public class TestGUIGameController {

    GameModel testModel;
    GameController testController;
    GUIView testView = GUIView.getInstance();
    
    @BeforeEach
    void setup() throws InvalidGridSizeException {
        testModel = new GameModel(3);
        testView = GUIView.getInstance();
        testController = new GameController(testView, testModel);
    }

    @Test
    /*
     * Test1: Test placing ships through the GUI view and that the model is updated accordingly
     */
    void testPlaceShips() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException{
        int[][] testPlayerShips = {{2,0,1}, {0,0,1}};
        testView.setPlayerShips(testPlayerShips);

        testController.playerGUISetup();

        Ship destroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship submarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, "A0");

        ShipGrid grid = new ShipGrid(3);
        grid.placeShip(destroyer);
        grid.placeShip(submarine);


        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 0; j ++){
                assertEquals(grid.getGrid()[i][j], testModel.getPlayerShipGrid().getGrid()[i][j]);
            }
        }
        
    }

    @Test
    /*
     * Test2: Test placing ships, including horizontal ships, through the GUI view and that the model is updated accordingly
     */
    void testPlaceShipsHorizontal() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException{
        int[][] testPlayerShips = {{0,0,0}, {2,0,1}};
        testView.setPlayerShips(testPlayerShips);

        testController.playerGUISetup();

        Ship destroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A0");
        Ship submarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, "C0");

        ShipGrid grid = new ShipGrid(3);
        grid.placeShip(destroyer);
        grid.placeShip(submarine);

        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 0; j ++){
                assertEquals(grid.getGrid()[i][j], testModel.getPlayerShipGrid().getGrid()[i][j]);
            }
        }
        
    }

    @Test
    /*
     * Test 3: Test a round played updates the model accordingly
     */
    void testRound() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        int[][] testPlayerShips = {{0,0,0}, {2,0,1}};
        testView.setPlayerShips(testPlayerShips);

        testController.playerGUISetup();

        Ship destroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A0");
        Ship submarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, "C0");

        ShipGrid grid = new ShipGrid(3);
        grid.placeShip(destroyer);
        grid.placeShip(submarine);

        ToggleButton testMove = new ToggleButton();
        testMove.setId("C1");
        testView.setCurrentMove(testMove);

        testController.GUIround(0);

        grid.checkHit("C1");

        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 0; j ++){
                assertEquals(grid.getGrid()[i][j], testModel.getPlayerShipGrid().getGrid()[i][j]);
            }
        }

    }
}
