import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.ShipType;

public class TestShipType {
    
    @Test
    /*
     * Test1: Test you can make instances of ShipTypes class.
     */
    void testConstructor(){
        ShipType ship = ShipType.SUBMARINE;
        assertNotNull(ship, "Test you can make an instance of a ship type");
        ship = ShipType.DESTROYER;
        assertNotNull(ship, "Test you can make instances for all ship types");
    }

    @Test
    /*
     * Test2: Test you can get lengths for instances of ship types.
     */
    void testShipLengths(){
        assertEquals(3, (ShipType.SUBMARINE).length, "Test length associated with a submarine is 3");
        assertEquals(2, (ShipType.DESTROYER).length, "Test length associated with a destroyer is 2");
    }
}
