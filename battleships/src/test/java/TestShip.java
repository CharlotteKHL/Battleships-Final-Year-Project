
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.Orientation;
import battleships.game.Ship;
import battleships.game.ShipType;

public class TestShip {

    private Ship testShip;

    @Test
    @BeforeEach
    /*
     * Test1: Test you can make instance of a ship and properties are set correctly.
     */
    void testConstructor() {
        testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        assertNotNull(testShip);
        assertEquals(ShipType.DESTROYER, testShip.getType(), "Test type is set correctly");
        assertEquals(Orientation.HORIZONTAL, testShip.getOrientation(), "Test orientation set correctly");
        assertEquals("A1", testShip.getStart(), "Test start is set correctly");
        assertEquals(2, testShip.getLength(), "Test length is set correctly");
        assertEquals(false, testShip.getDestroyed(), "Test destroyed is set to false as default");
    }

    @Test
    /*
     * Test2: Test you can update when a part of a ship is destroyed
     */
    void testUpdateDestroyed() {
        testShip.updateDestroyed();
        assertEquals(1, testShip.getPartsDestroyed(), "Test when updated a part of the ship is destroyed");
    }

    @Test
    /*
     * Test3: Test a ship is set to destroyed when its entire length has been hit
     */
    void testDestroyed() {
        assertEquals(false, testShip.getDestroyed(), "Test initially not destroyed");
        testShip.updateDestroyed();
        testShip.updateDestroyed();
        assertEquals(0, testShip.getPartsDestroyed(), "Test ship has all parts destroyed");
        assertEquals(true, testShip.getDestroyed(), "Test ship now set to destroyed now all parts are destroyed");
    }
}
