
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;
import battleships.game.Orientation;
import battleships.game.PegType;
import battleships.game.Ship;
import battleships.game.ShipGrid;
import battleships.game.ShipType;

public class TestShipGrid {

    @Test
    /*
     * Test1: Test class exists.
     */
    void testConstructor() {
        ShipGrid testShipGrid = new ShipGrid();
        assertNotNull(testShipGrid);
    }

    @Test
    /*
     * Test2: Test the grid changes size depending on input.
     */
    void testConstructorWithParameter() throws InvalidGridSizeException {
        ShipGrid testShipGrid = new ShipGrid(3);
        assertNotNull(testShipGrid);
        assertEquals(3, testShipGrid.getSize());

        ShipGrid testGridTwo = new ShipGrid(4);
        assertEquals(4, testGridTwo.getSize());
    }

    @Test
    /*
     * Test3: Test adding ships.
     */
    void testGridAdd() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);
        assertEquals(1, testShipGrid.getShipNumber());

        Ship testShip2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");
        testShipGrid.placeShip(testShip2);
        assertEquals(2, testShipGrid.getShipNumber());

    }

    @Test
    /*
     * Test4: Test hits
     */
    void testForHits() throws InvalidGridSpaceException, InvalidGridSizeException, InvalidShipPlacementException {
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);

        assertEquals(PegType.HIT, testShipGrid.checkHit("A1"));
        assertEquals(PegType.HIT, testShipGrid.checkHit("B1"));
        assertEquals(PegType.MISS, testShipGrid.checkHit("A2"));
        assertEquals(PegType.MISS, testShipGrid.checkHit("C2"));

    }

    @Test
    /*
     * Test5: Test out of range hits
     */
    void testForHitsExceptions() throws InvalidGridSpaceException, InvalidGridSizeException, InvalidShipPlacementException {
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);
        InvalidGridSpaceException e = assertThrows(InvalidGridSpaceException.class, () -> testShipGrid.checkHit("D2"));
        assertEquals("This grid space is off the grid", e.getMessage());

        e = assertThrows(InvalidGridSpaceException.class, () -> testShipGrid.checkHit("@]"));
        assertEquals("This grid space includes invalid characters", e.getMessage());

        e = assertThrows(InvalidGridSpaceException.class, () -> testShipGrid.checkHit("B102"));
        assertEquals("This grid space is not the right length, keep it to 2 characters long, e.g. A1", e.getMessage());
    }

    @Test
    /*
     * Test6: Test invalid size inputs for constructor
     */
    void testForSizeExceptions() throws InvalidGridSizeException {
        InvalidGridSizeException e = assertThrows(InvalidGridSizeException.class, () -> new ShipGrid(330));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());

        e = assertThrows(InvalidGridSizeException.class, () -> new ShipGrid(-20));
        assertEquals("Invalid grid size, must be between 3 and 10", e.getMessage());
    }

    @Test
    /*
     * Test7: Test default constructor to initialise default size of 10
     */
    void testDefaultConstructorSize() throws InvalidGridSpaceException, InvalidShipPlacementException {
        ShipGrid testShipGrid = new ShipGrid();
        assertEquals(10, testShipGrid.getSize());

        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);

        assertEquals(PegType.HIT, testShipGrid.checkHit("A1"));
        assertEquals(-1, testShipGrid.getGrid()[1][0]);
        assertEquals(PegType.HIT, testShipGrid.checkHit("B1"));
        assertEquals(PegType.MISS, testShipGrid.checkHit("A2"));
        assertEquals(PegType.MISS, testShipGrid.checkHit("J9"));
        assertEquals(PegType.MISS, testShipGrid.checkHit("A9"));

    }

    @Test
    /*
     * Test8: Test ship destruction
     */
    void testShipSinking() throws InvalidGridSpaceException, InvalidShipPlacementException {
        ShipGrid testShipGrid = new ShipGrid();

        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);
        testShipGrid.checkHit("A1");
        assertEquals(0, testShipGrid.getShipsSunk());
        testShipGrid.checkHit("B1");
        assertEquals(1, testShipGrid.getShipsSunk());

        Ship testShip2 = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, "D2");
        testShipGrid.placeShip(testShip2);
        testShipGrid.checkHit("D2");
        testShipGrid.checkHit("D3");
        testShipGrid.checkHit("D4");
        assertEquals(2, testShipGrid.getShipsSunk());

    }

    @Test
    /*
     * Test9: Testing adding a ship with an invalid start grid space
     */
    void testShipInvalidStart() throws InvalidGridSizeException {

        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "F2");
        InvalidShipPlacementException e = assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip));
        assertEquals("The head of this ship is placed off the grid", e.getMessage());

        testShip.setStart("P1");
        assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip));
        assertEquals(0, testShipGrid.getShipNumber());

    }

    @Test
    /*
     * Test10: Testing adding a ship where it goes off the edge of the grid
     */
    void testShipPlaceOffEdge() throws InvalidGridSizeException {
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "A2");

        InvalidShipPlacementException e = assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip));
        assertEquals("Ship cannot be placed here, the tail end is off the grid", e.getMessage());

        Ship testShip2 = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "C2");
        e = assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip2));
        assertEquals("Ship cannot be placed here, the tail end is off the grid", e.getMessage());

        assertEquals(0, testShipGrid.getShipNumber());

    }

    @Test
    /*
     * Test11: Testing adding a ship onto where another ship is placed
     */
    void testAddingShipsOnEachOther() throws InvalidShipPlacementException, InvalidGridSizeException, InvalidGridSpaceException {
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "A1");
        testShipGrid.placeShip(testShip);

        Ship testShip2 = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A2");
        InvalidShipPlacementException e = assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip2));
        assertEquals("Ship cannot be placed here, there is another ship in this grid space", e.getMessage());
        assertEquals(1, testShipGrid.getShipNumber());

        Ship testShip3 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "A1");
        e = assertThrows(InvalidShipPlacementException.class, () -> testShipGrid.placeShip(testShip3));
        assertEquals("Ship cannot be placed here, there is another ship in this grid space", e.getMessage());
        assertEquals(1, testShipGrid.getShipNumber());

    }

}
