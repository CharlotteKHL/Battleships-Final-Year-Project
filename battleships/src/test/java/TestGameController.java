
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;

public class TestGameController {

    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();
    private AsciiGameView testView;
    private GameModel testModel;
    private GameController testController;
    private static Scanner scanner;

    //https://www.baeldung.com/java-junit-testing-system-in
    void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @BeforeEach
    public void setUp() throws InvalidGridSizeException {
        testView = new AsciiGameView();
        testModel = new GameModel(3);
        testController = new GameController(testView, testModel);
        System.setOut(new PrintStream(streamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(printOut);
    }

    @AfterAll
    public static void close() {
        scanner.close();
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
    void testGameSetup() {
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
            0 [   ^ ]
            1 [   ^ ]
            2 [ <<< ]""", streamCaptor.toString().trim());

    }

    @Test
    /*
     * Test3: Test player ship grid setup
     */
    void testPlayerSetup() {
        testController.setup();
        provideInput("H\nA0\nH\nA2");
        scanner = new Scanner(System.in);
        testController.playerSetup(scanner);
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
            0 [ <<  ]
            1 [     ]
            2 [ <<< ]""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);

    }

    @Test
    /*
     * Test4: Test invalid player input to setup
     */
    void testInvalidPlayerSetup() {
        testController.setup();
        provideInput("A\nD\nH\nNA\nA0\nL\nH\nZ0\n@\nA2");
        scanner = new Scanner(System.in);
        testController.playerSetup(scanner);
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
            0 [ <<  ]
            1 [     ]
            2 [ <<< ]""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);
    }

    @Test
    /*
     * Test5: Test a game round
     */
    void testRound() {
        testController.setup();
        provideInput("H\nA0\nH\nA2");
        scanner = new Scanner(System.in);
        testController.playerSetup(scanner);

        provideInput("A0");
        scanner = new Scanner(System.in);
        streamCaptor.reset();

        testController.round(scanner);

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
            A miss!\nThe enemy has attacked A0, your ship was hit!\r
            *  A B C
            0 [ x<  ]
            1 [     ]
            2 [ <<< ]""";

        String actual = streamCaptor.toString().trim();
        assertEquals(expected, actual);
        scanner.close();

    }

    @Test
    /*
     * Test6: Test a game round where the user has invalid input
     */
    void testInvalidRound() {
        testController.setup();
        provideInput("H\nA0\nH\nA2");
        scanner = new Scanner(System.in);
        testController.playerSetup(scanner);

        provideInput("Z0\nd\nA0");
        scanner = new Scanner(System.in);
        streamCaptor.reset();

        testController.round(scanner);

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
            A miss!\nThe enemy has attacked A0, your ship was hit!\r
            *  A B C
            0 [ x<  ]
            1 [     ]
            2 [ <<< ]""";

        String actual = streamCaptor.toString().trim();
        assertEquals(expected, actual);
        scanner.close();
    }

    @Test
    /*
     * Test7: Test running a game.
     */
    void gameRun() {
        provideInput("H\nA0\nH\nA2\nA0\nA2\nC0\nC2\nB2\nC1");
        testController.game();

        String expected = """
            Welcome to battleships!\r
            \r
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
            0 [ <<  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Game Start >>\r
            \r
            << Round 1 >>\r
            \r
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
            A miss!\nThe enemy has attacked A0, your ship was hit!\r
            *  A B C
            0 [ x<  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 2 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2 [][][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2  X[][]
            \r
            A hit!\nThe enemy has attacked B0, your ship was hit!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 3 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2  X[][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[][]
            \r
            A hit!\nThe enemy has attacked C0, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 4 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[] X
            \r
            A hit!\nThe enemy has attacked A1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r         
            << Round 5 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[] X
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X X X
            \r
            A hit!\nThe enemy has attacked B1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 6 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X X X
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][] X
            2  X X X
            \r
            A hit!\nThe enemy has attacked C1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            Congrats, you won!\r
            \r
            << Game End >>""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);
    }

    @Test
    /*
     * Test8: Test illegal move.
     */
    void testIllegalMove() {
        provideInput("H\nA0\nH\nA2\nA0\nA2\nA2\nC0\nC2\nB2\nC1");
        testController.game();

        String expected = """
            Welcome to battleships!\r
            \r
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
            0 [ <<  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Game Start >>\r
            \r
            << Round 1 >>\r
            \r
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
            A miss!\nThe enemy has attacked A0, your ship was hit!\r
            *  A B C
            0 [ x<  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 2 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2 [][][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2  X[][]
            \r
            A hit!\nThe enemy has attacked B0, your ship was hit!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 3 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[][]
            1 [][][]
            2  X[][]
            \r
            Input the space of your next move:\r
            You have already attacked this grid space, pick another\r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[][]
            \r
            A hit!\nThe enemy has attacked C0, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 4 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[][]
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[] X
            \r
            A hit!\nThe enemy has attacked A1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r         
            << Round 5 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X[] X
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X X X
            \r
            A hit!\nThe enemy has attacked B1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            << Round 6 >>\r
            \r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][][]
            2  X X X
            \r
            Input the space of your next move:\r
            Current peg board:\r
            *  A B C 
            0  O[] X
            1 [][] X
            2  X X X
            \r
            A hit!\nThe enemy has attacked C1, they have missed!\r
            *  A B C
            0 [ xx  ]
            1 [     ]
            2 [ <<< ]
            \r
            Congrats, you won!\r
            \r
            << Game End >>""";

        String actual = streamCaptor.toString().trim();

        assertEquals(expected, actual);
    }
    

}
