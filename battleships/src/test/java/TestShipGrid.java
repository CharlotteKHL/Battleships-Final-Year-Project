import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.ShipGrid;

public class TestShipGrid {

    @Test
    void testConstructor(){
        ShipGrid testShipGrid = new ShipGrid();
        assertNotNull(testShipGrid);
    }

    @Test
    void testConstructorWithParameter(){
        ShipGrid testShipGrid = new ShipGrid(3);
        assertNotNull(testShipGrid);
        assertEquals(9, testShipGrid.getSize());

        ShipGrid testGridTwo = new ShipGrid(4);
        assertEquals(16, testGridTwo.getSize());
    }
}
