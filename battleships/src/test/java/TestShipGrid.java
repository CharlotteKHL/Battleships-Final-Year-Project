import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.ShipGrid;

public class TestShipGrid {

    @Test
    void testConstructor(){
        ShipGrid testShipGrid = new ShipGrid();
        assertNotNull(testShipGrid);
    }
}
