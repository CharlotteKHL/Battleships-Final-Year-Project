import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.AsciiGameView;
import battleships.game.InvalidGridSizeException;
import battleships.game.InvalidGridSpaceException;
import battleships.game.InvalidShipPlacementException;
import battleships.game.Orientation;
import battleships.game.PegGrid;
import battleships.game.PegType;
import battleships.game.Ship;
import battleships.game.ShipGrid;
import battleships.game.ShipType;

public class TestAsciiGameView {
    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();
    private AsciiGameView testView = new AsciiGameView();

    //https://www.baeldung.com/java-junit-testing-system-in
    void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @BeforeEach
    public void setUp() {
        testView = new AsciiGameView();
        System.setOut(new PrintStream(streamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(printOut);
    }

    @Test
    /*
     * Test1: Test constructor
     */
    void testConstructor() {
        assertNotNull(testView);
    }

    @Test
    /*
     * Test2: Test printing peg grids from model
     */
    void testPegGridPrints() throws InvalidGridSizeException, InvalidGridSpaceException {
        PegGrid testGrid = new PegGrid(3);
        testView.printPegGrid(testGrid.getGrid());
        assertEquals("""
                     *  A B C 
                     0 [][][]
                     1 [][][]
                     2 [][][]""", streamCaptor.toString().trim());

        
        testGrid.addPeg(PegType.HIT, "A0");
        testGrid.addPeg(PegType.HIT, "A1");
        testGrid.addPeg(PegType.MISS, "A2");
        
        streamCaptor.reset();
        
        testView.printPegGrid(testGrid.getGrid());

        assertEquals("""
            *  A B C 
            0  X[][]
            1  X[][]
            2  O[][] """, streamCaptor.toString().trim());

        streamCaptor.reset();

        PegGrid testGrid2 = new PegGrid(8);

        testView.printPegGrid(testGrid2.getGrid());

        assertEquals("""
            *  A B C D E F G H
            0 [][][][][][][][]
            1 [][][][][][][][]
            2 [][][][][][][][]
            3 [][][][][][][][]
            4 [][][][][][][][]
            5 [][][][][][][][]
            6 [][][][][][][][]
            7 [][][][][][][][] """, streamCaptor.toString().trim());

        
        testGrid2.addPeg(PegType.HIT, "G5");
        testGrid2.addPeg(PegType.MISS, "F2");
        testGrid2.addPeg(PegType.HIT, "B7");

        streamCaptor.reset();
        testView.printPegGrid(testGrid2.getGrid());
        
        assertEquals("""
            *  A B C D E F G H
            0 [][][][][][][][]
            1 [][][][][][][][]
            2 [][][][][] O[][]
            3 [][][][][][][][]
            4 [][][][][][][][]
            5 [][][][][][] X[]
            6 [][][][][][][][]
            7 [] X[][][][][][] """, streamCaptor.toString().trim());

    }

    @Test
    /*
     * Test3: Test printing ship grids from model
     */
    void testShipGridPrints() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        ShipGrid testGrid = new ShipGrid(3);

        testView.printShipGrid(testGrid.getGrid(), testGrid.getShips());

        assertEquals("""
            *  A B C
            0 [     ]
            1 [     ]
            2 [     ]""", streamCaptor.toString().trim());

        streamCaptor.reset();

        Ship testShip = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, "A0");
        testGrid.placeShip(testShip);

        testView.printShipGrid(testGrid.getGrid(), testGrid.getShips());

        assertEquals("""
            *  A B C
            0 [ ==  ]
            1 [     ]
            2 [     ]""", streamCaptor.toString().trim());

    
        streamCaptor.reset();
        Ship testShip2 = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C1");
        testGrid.placeShip(testShip2);

        testView.printShipGrid(testGrid.getGrid(), testGrid.getShips());

        assertEquals("""
            *  A B C
            0 [ ==  ]
            1 [   ‖ ]
            2 [   ‖ ]""", streamCaptor.toString().trim());
        
        testGrid.checkHit("A0");
        streamCaptor.reset();

        testView.printShipGrid(testGrid.getGrid(), testGrid.getShips());

        assertEquals("""
            *  A B C
            0 [ x=  ]
            1 [   ‖ ]
            2 [   ‖ ]""", streamCaptor.toString().trim());

        ShipGrid testGridLarge = new ShipGrid(5);
        streamCaptor.reset();
        testView.printShipGrid(testGridLarge.getGrid(), testGrid.getShips());

        assertEquals("""
            *  A B C D E 
            0 [       ]
            1 [       ]
            2 [       ]
            3 [       ]
            4 [       ]""", streamCaptor.toString().trim());

        Ship testShip3 = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, "D2");
        testGridLarge.placeShip(testShip3);

        streamCaptor.reset();
        testView.printShipGrid(testGridLarge.getGrid(), testGridLarge.getShips());

        assertEquals("""
            *  A B C D E 
            0 [       ]
            1 [       ]
            2 [    ‖  ]
            3 [    ‖  ]
            4 [    ‖  ]""", streamCaptor.toString().trim());

    }

    @Test
    /*
     * Test4 : Test round menu to receive the next move
     */
    void testRoundMenu(){
        provideInput("A1\nB5");
        
        Scanner scanner = new Scanner(System.in);
        testView.RoundMenu(scanner);
        assertEquals("Input the space of your next move:", streamCaptor.toString().trim());
        assertEquals("A1", testView.getCurrentMove());

        streamCaptor.reset();
        
        testView.RoundMenu(scanner);
        assertEquals("Input the space of your next move:", streamCaptor.toString().trim());
        assertEquals("B5", testView.getCurrentMove());

        scanner.close();
    }

    @Test
    /*
     * Test5: Test updating and presenting the result of a round to the user
     */
    void testRoundResult(){
        testView.setEnemyMove("A1", PegType.HIT);
        testView.setCurrentResult(PegType.HIT);
        testView.printCurrentResult();
        assertEquals("A hit!\nThe enemy has attacked A1, your ship was hit!", streamCaptor.toString().trim());


        streamCaptor.reset();

        testView.setEnemyMove("B1", PegType.MISS);
        testView.setCurrentResult(PegType.MISS);
        testView.printCurrentResult();
        assertEquals("A miss!\nThe enemy has attacked B1, they have missed!", streamCaptor.toString().trim());

    }

    @Test
    /*
     * Test6: Test presenting error messages to the user
     */
    void testErrorMessage(){
        testView.setErrorMessage("Error1");
        testView.printErrorMessage();
        assertEquals("Error: Error1", streamCaptor.toString().trim());

        streamCaptor.reset();

        testView.setErrorMessage("Error2");
        testView.printErrorMessage();
        assertEquals("Error: Error2", streamCaptor.toString().trim());

        streamCaptor.reset();

        testView.setErrorMessage("Error3");
        testView.printErrorMessage();
        assertEquals("Error: Error3", streamCaptor.toString().trim());
    }

    @Test
    /*
     * Test7: Test presenting the winner to the user
     */
    void testPrintWinner(){
        testView.printWinner();
        assertEquals("Keep playing, there is no winner yet", streamCaptor.toString().trim());

        streamCaptor.reset();

        testView.setWinner("Player");
        testView.printWinner();
        assertEquals("Congrats, you won!", streamCaptor.toString().trim());

        streamCaptor.reset();

        testView.setWinner("Enemy");
        testView.printWinner();
        assertEquals("Better luck next time, you lost!", streamCaptor.toString().trim());

    }
    
}
