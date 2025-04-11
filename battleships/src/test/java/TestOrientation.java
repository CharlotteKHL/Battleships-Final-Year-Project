
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import battleships.game.Orientation;

/**
 * Test class for Orientation Enum cass.
 */
public class TestOrientation {

  @Test
  /*
   * Test1: Test you can make instances of Orientation class.
   */
  void testConstructor() {
    Orientation type = Orientation.HORIZONTAL;
    assertNotNull(type, "Test you can make an instance of orientation");
    assertEquals(Orientation.HORIZONTAL, type,
        "Test orientation assigned is horizontal as expected");
    type = Orientation.VERTICAL;
    assertNotNull(type, "Test you can make instances for all orientations");
    assertEquals(Orientation.VERTICAL, type, "Test orientation assigned is vertical as expected");

  }

}
