
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.Orientation;
import battleships.game.Ship;
import battleships.game.ShipType;

public class TestShip {

    @Test
    /*
     * Test1: Test you can make instance of a ship and properties are set correctly.
     */
    void testConstructor() {
        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A1");
        assertNotNull(testShip);
        assertEquals(ShipType.DESTROYER, testShip.getType(), "Test type is set correctly");
        assertEquals(Orientation.HORIZONTAL, testShip.getOrientation(), "Test orientation set correctly");
        assertEquals("A1", testShip.getStart(), "Test start is set correctly");
        assertEquals(2, testShip.getLength(), "Test length is set correctly");
        assertEquals(false, testShip.getDestroyed(), "Test destroyed is set to false as default");

    }
}
