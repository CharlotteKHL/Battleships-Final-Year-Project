
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;
import battleships.game.Orientation;
import battleships.game.PegGrid;
import battleships.game.PegType;
import battleships.game.Ship;
import battleships.game.ShipGrid;
import battleships.game.ShipType;

public class TestGameModel {

    @Test
    /*
     * Test1: Test class initialisation
     */
    void testConstructor() throws InvalidGridSizeException {
        GameModel testModel = new GameModel();
        assertNotNull(testModel);
    }

    @Test
    /*
     * Test2: Test initialisation with size parameter
     */
    void testSizeConstructor() throws InvalidGridSizeException {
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

    @Test
    /*
     * Test4: Test default constructor set size to 10
     */
    void testDefaultConstructorSize() throws InvalidGridSizeException {
        GameModel testModel = new GameModel();
        assertEquals(10, testModel.getSize());

    }

    @Test
    /*
     * Test5: Test initialisation of enemy and player grids
     */
    void testGridInitialisation() throws InvalidGridSizeException {
        GameModel testModel = new GameModel();
        assertEquals(PegGrid.class, testModel.getEnemyPegGrid().getClass());
        assertEquals(10, testModel.getEnemyPegGrid().getSize());

        assertEquals(PegGrid.class, testModel.getPlayerPegGrid().getClass());
        assertEquals(10, testModel.getPlayerPegGrid().getSize());

        assertEquals(ShipGrid.class, testModel.getEnemyShipGrid().getClass());
        assertEquals(10, testModel.getEnemyShipGrid().getSize());

        assertEquals(ShipGrid.class, testModel.getPlayerShipGrid().getClass());
        assertEquals(10, testModel.getPlayerShipGrid().getSize());

        testModel = new GameModel(4);
        assertEquals(PegGrid.class, testModel.getEnemyPegGrid().getClass());
        assertEquals(4, testModel.getEnemyPegGrid().getSize());

        assertEquals(PegGrid.class, testModel.getPlayerPegGrid().getClass());
        assertEquals(4, testModel.getPlayerPegGrid().getSize());

        assertEquals(ShipGrid.class, testModel.getEnemyShipGrid().getClass());
        assertEquals(4, testModel.getEnemyShipGrid().getSize());

        assertEquals(ShipGrid.class, testModel.getPlayerShipGrid().getClass());
        assertEquals(4, testModel.getPlayerShipGrid().getSize());
    }

    @Test
    /*
     * Test6: Test update ship grids
     */
    void testGridUpdates() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        GameModel testModel = new GameModel(3);
        Ship ship = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testModel.updateEnemyShipGrid(ship);

        Ship ship2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");

        testModel.updatePlayerShipGrid(ship2);

        assertEquals(1, testModel.getEnemyShipGrid().getShipNumber());
        assertEquals(1, testModel.getPlayerShipGrid().getShipNumber());

        assertEquals(ship, testModel.getEnemyShipGrid().getShips().get(0));
        assertEquals(ship2, testModel.getPlayerShipGrid().getShips().get(0));

        Ship shipInvalid = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "O1");
        InvalidShipPlacementException e = assertThrows(InvalidShipPlacementException.class, () -> testModel.updateEnemyShipGrid(shipInvalid));
        assertEquals("The head of this ship is placed off the grid", e.getMessage());

        Ship shipOffEdge = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "C1");
        e = assertThrows(InvalidShipPlacementException.class, () -> testModel.updateEnemyShipGrid(shipOffEdge));
        assertEquals("Ship cannot be placed here, the tail end is off the grid", e.getMessage());

        Ship shipOnTopOfAnother = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        e = assertThrows(InvalidShipPlacementException.class, () -> testModel.updateEnemyShipGrid(shipOnTopOfAnother));
        assertEquals("Ship cannot be placed here, there is another ship in this grid space", e.getMessage());

        Ship shipStartInvalid = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A100");
        InvalidGridSpaceException a = assertThrows(InvalidGridSpaceException.class, () -> testModel.updateEnemyShipGrid(shipStartInvalid));
        assertEquals("This grid space is not the right length, keep it to 2 characters long, e.g. A1", a.getMessage());

    }

    @Test
    /*
     * Test7: Test update peg grids
     */
    void testPegGridUpdates() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        GameModel testModel = new GameModel(3);
        Ship ship = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testModel.updateEnemyShipGrid(ship);

        Ship ship2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");
        testModel.updatePlayerShipGrid(ship2);

        assertEquals(true, testModel.updateEnemyPegGrid("C1"));
        assertEquals(false, testModel.updateEnemyPegGrid("C0"));
        assertEquals(true, testModel.updateEnemyPegGrid("C2"));

        assertEquals(PegType.HIT, testModel.getEnemyPegGrid().checkPeg("C1"));
        assertEquals(PegType.MISS, testModel.getEnemyPegGrid().checkPeg("C0"));
        assertEquals(PegType.HIT, testModel.getEnemyPegGrid().checkPeg("C2"));

        assertEquals(true, testModel.updatePlayerPegGrid("A1"));
        assertEquals(false, testModel.updatePlayerPegGrid("C0"));
        assertEquals(true, testModel.updatePlayerPegGrid("B1"));

        assertEquals(PegType.HIT, testModel.getPlayerPegGrid().checkPeg("A1"));
        assertEquals(PegType.HIT, testModel.getPlayerPegGrid().checkPeg("B1"));
        assertEquals(PegType.MISS, testModel.getPlayerPegGrid().checkPeg("C0"));

    }

    @Test
    /*
     * Test8: Test check winner (win condition is all ships on grid destroyed)
     */
    void testWinner() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        GameModel testModel = new GameModel(3);
        Ship ship = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testModel.updateEnemyShipGrid(ship);

        Ship ship2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");
        testModel.updatePlayerShipGrid(ship2);

        assertEquals("None", testModel.checkWinner());

        testModel.updatePlayerPegGrid("A1");
        testModel.updatePlayerPegGrid("B1");

        assertEquals("Player", testModel.checkWinner());

        Ship ship3 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");
        testModel.updateEnemyShipGrid(ship3);

        assertEquals("None", testModel.checkWinner());

        testModel.updateEnemyPegGrid("C1");
        testModel.updateEnemyPegGrid("C2");

        assertEquals("Enemy", testModel.checkWinner());

    }

}
