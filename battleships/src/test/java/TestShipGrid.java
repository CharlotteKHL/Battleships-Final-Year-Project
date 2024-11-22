import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.Orientation;
import battleships.game.Ship;
import battleships.game.ShipGrid;
import battleships.game.ShipType;

public class TestShipGrid {

    @Test
    /*
     * Test1: Test class exists.
     */
    void testConstructor(){
        ShipGrid testShipGrid = new ShipGrid();
        assertNotNull(testShipGrid);
    }


    @Test
    /*
     * Test2: Test the grid changes size depending on input.
     */
    void testConstructorWithParameter(){
        ShipGrid testShipGrid = new ShipGrid(3);
        assertNotNull(testShipGrid);
        assertEquals(9, testShipGrid.getSize());

        ShipGrid testGridTwo = new ShipGrid(4);
        assertEquals(16, testGridTwo.getSize());
    }

    @Test
    /*
     * Test3: Test adding ships.
     */
    void testGridAdd(){
        ShipGrid testShipGrid = new ShipGrid(3);
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        testShipGrid.placeShip(testShip);
        assertEquals(1, testShipGrid.getShipNumber());

        Ship testShip2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "B1");
        testShipGrid.placeShip(testShip2);
        assertEquals(2, testShipGrid.getShipNumber());
        
    }
}
