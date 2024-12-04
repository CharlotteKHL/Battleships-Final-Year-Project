
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.PegType;

public class TestPegType {

    @Test
    /*
     * Test1: Test you can make instances of PegType class.
     */
    void testConstructor() {
        PegType testPeg = PegType.HIT;
        assertNotNull(testPeg, "Test you can make an instance of a peg type");
        assertEquals(PegType.HIT, testPeg, "Test type assigned is hit as expected");

        testPeg = PegType.MISS;
        assertNotNull(testPeg, "Test you can make instances for miss peg type");
        assertEquals(PegType.MISS, testPeg, "Test type assigned is miss as expected");

        testPeg = PegType.NONE;
        assertNotNull(testPeg, "Test you can make instances for miss peg type");
        assertEquals(PegType.NONE, testPeg, "Test type assigned is none as expected");

    }
}
