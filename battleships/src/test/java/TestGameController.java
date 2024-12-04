import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;

public class TestGameController {
    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();
    private AsciiGameView testView;
    private GameModel testModel;
    private GameController testController;

        //https://www.baeldung.com/java-junit-testing-system-in
    void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @BeforeEach
    public void setUp() throws InvalidShipPlacementException, InvalidGridSizeException, InvalidGridSpaceException {
        testController = new GameController();
        testController.setup();
        System.setOut(new PrintStream(streamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(printOut);
    }

    @Test
    /*
     * Test1: Test class existence and construction
     */
    void testConstructor() throws InvalidGridSizeException {
        assertNotNull(testController);
    }

    @Test
    /*
     * Test2: Test game setup
     */
    void testGameSetup() throws InvalidShipPlacementException, InvalidGridSizeException, InvalidGridSpaceException {
        testController.setup();
        
        assertNotNull(testController.getView());
        assertNotNull(testController.getModel());

        assertEquals(GameModel.class, testController.getModel().getClass());
        assertEquals(AsciiGameView.class, testController.getView().getClass());

        assertEquals(2, testController.getModel().getEnemyShipGrid().getShipNumber());

        int[][] grid = testController.getModel().getEnemyShipGrid().getGrid();
        assertEquals(2, grid[2][0]);
        assertEquals(2, grid[2][1]);
        assertEquals(2, grid[2][2]);
        assertEquals(1, grid[0][2]);
        assertEquals(1, grid[1][2]);
        assertEquals(0, grid[0][0]);
        assertEquals(0, grid[0][1]);
        assertEquals(0, grid[1][0]);
        assertEquals(0, grid[1][1]);

        testController.getView().printShipGrid(grid, testController.getModel().getEnemyShipGrid().getShips());
        
        assertEquals("""
            *  A B C
            0 [   ‖ ]
            1 [   ‖ ]
            2 [ === ]""", streamCaptor.toString().trim());

    }

    @Test
    /*
     * Test3: Test player ship grid setup
     */
    void testPlayerSetup() {
        provideInput("H\nA0\nH\nA2");
        testController.playerSetup();
        String expected = """
            *  A B C
            0 [     ]
            1 [     ]
            2 [     ]\n\r
            What orientation do you want to place your destroyer (H/V)? [==]\r
            Where do you want to place your destroyer? [==]\r
            What orientation do you want to place your submarine (H/V)? [===]\r
            Where do you want to place your submarine? [===]\r
            Your ship grid:\r
            *  A B C
            0 [ ==  ]
            1 [     ]
            2 [ === ]""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);

    }

    @Test
    /*
     * Test4: Test invalid player input to setup
     */
    void testInvalidPlayerSetup() {
        provideInput("A\nD\nH\nNA\nA0\nL\nH\nZ0\n@\nA2");
        testController.playerSetup();
        String expected = """
            *  A B C
            0 [     ]
            1 [     ]
            2 [     ]\n\r
            What orientation do you want to place your destroyer (H/V)? [==]\r
            What orientation do you want to place your destroyer (H/V)? [==]\r
            What orientation do you want to place your destroyer (H/V)? [==]\r
            Where do you want to place your destroyer? [==]\r
            Please make sure your ship stays within the grid\r
            Where do you want to place your destroyer? [==]\r
            What orientation do you want to place your submarine (H/V)? [===]\r
            What orientation do you want to place your submarine (H/V)? [===]\r
            Where do you want to place your submarine? [===]\r
            Please make sure your ship stays within the grid\r
            Where do you want to place your submarine? [===]\r
            Please make sure your ship stays within the grid\r
            Where do you want to place your submarine? [===]\r
            Your ship grid:\r
            *  A B C
            0 [ ==  ]
            1 [     ]
            2 [ === ]""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);
    }

    @Test
    /*
     * Test5: Test a game round
     */
    void testRound() throws InvalidGridSpaceException {
        provideInput("H\nA0\nH\nA2");
        testController.playerSetup();

        provideInput("A0");
        streamCaptor.reset();
    
        testController.round();

        String expected = """
            Current peg board:\r
            *  A B C 
            0 [][][]
            1 [][][]
            2 [][][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2 [][][]
            \r
            A miss!\nThe enemy has attacked A0, your ship was hit!""";

        String actual = streamCaptor.toString().trim();
        assertEquals(expected, actual);
        
    }

    @Test
    /*
     * Test6: Test a game round where the user has invalid input
     */
    void testInvalidRound() throws InvalidGridSpaceException{
        provideInput("H\nA0\nH\nA2");
        testController.playerSetup();

        provideInput("Z0\nd\nA0");
        streamCaptor.reset();
    
        testController.round();

        String expected = """
            Current peg board:\r
            *  A B C 
            0 [][][]
            1 [][][]
            2 [][][]
            \r
            Input the space of your next move:\r
            Please make sure your move is on the grid\r
            Input the space of your next move:\r
            Please make sure your move is on the grid\r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2 [][][]
            \r
            A miss!\nThe enemy has attacked A0, your ship was hit!""";

        String actual = streamCaptor.toString().trim();
        assertEquals(expected, actual);
    }
    

}
