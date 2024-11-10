import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.Orientation;

public class TestOrientation {
    
    @Test
    /*
     * Test1: Test you can make instances of Orientation class.
     */
    void testConstructor(){
        Orientation type = Orientation.HORIZONTAL;
        assertNotNull(type, "Test you can make an instance of a ship type");
        assertEquals(Orientation.HORIZONTAL, type, "Test type assigned is horizontal as expected");
        type = Orientation.VERTICAL;
        assertNotNull(type, "Test you can make instances for all orientations");
        assertEquals(Orientation.VERTICAL, type, "Test type assigned is vertical as expected");

    }

}
