import java.awt.Button;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

import battleships.game.GUIView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;
import battleships.game.PegType;
import javafx.event.ActionEvent;
import javafx.scene.control.ToggleButton;

@TestInstance(Lifecycle.PER_CLASS)
public class TestGUIView {

    GUIView testView;
    GameController testController;
    GameModel testModel;

    @BeforeAll
    public void GUISetup(){
        testView = GUIView.getInstance();
    }

    @BeforeEach
    public void setup() throws InvalidGridSizeException {
        testModel = new GameModel();
        testController = new GameController(testView,testModel);
    }

    @Test
    /*
     * Test1: Test class existence
     */
    void testConstructor(){
        assertNotNull(testView);
    }

    @Test
    /*
     * Test2: Test vertical and horizontal changes
     */
    void testShipRotation(){
        Button button = new Button();
        javafx.event.ActionEvent event = new javafx.event.ActionEvent();

        testView.horizontal(event);
        assertEquals(false, testView.getVertical());

        testView.vertical(event);
        assertEquals(true, testView.getVertical());

    }

    @Test
    /*
     * Test4: Test overlapping ships
     */
    void testOverlap(){
        int[][] testShips = {{0,1,1}, {0,1,1}};
        testView.setPlayerShips(testShips);
        assertEquals(true, testView.checkOverlap());

        int[][] testShips2 = {{0,1,1}, {2,0,1}};
        testView.setPlayerShips(testShips2);
        assertEquals(false, testView.checkOverlap());

        int[][] testShips3 = {{0,1,0}, {1,0,1}};
        testView.setPlayerShips(testShips3);
        assertEquals(true, testView.checkOverlap());

        testView.setVertical(false);

        int[][] testShips4 = {{0,0,0}, {0,2,0}};
        testView.setPlayerShips(testShips4);
        assertEquals(false, testView.checkOverlap());

    }

    @Test
    /*
     * Test5: Test changing the error label
     */
    void testErrorLabel(){
        testView.changeErrorLabel(1);
        assertEquals("The ship is out of bounds, re-place it within the water", testView.getErrorLabel());
        testView.changeErrorLabel(2);
        assertEquals("Click on the grid to place your ship", testView.getErrorLabel());

        int[][] testShips = {{0,1,1}, {0,1,1}};

        testView.setPlayerShips(testShips);
        testView.setLabelText("Place ship 2");
        testView.setCurrentShip();

        testView.changeErrorLabel(1);
        assertEquals("A ship is already placed here, choose another place", testView.getErrorLabel());
    }

    @Test
    /*
     * Test6: Test user choosing the space to attack
     */
    void testChoosingAttackSpace(){
        ToggleButton button = new ToggleButton();
        button.setId("C0");
        ActionEvent event = new ActionEvent(button, button);
        testView.showCurrentPeg(event);

        assertEquals("C0", testView.getCurrentMove());
    }

    @Test
    /*
     * Test7: Test enemy move being set
     */
    void testEnemyMoveUpdate(){
        testView.setEnemyMove("A0");
        assertEquals("The enemy has attacked A0", testView.getUpdateLabel());
    }

    @Test
    /*
     * Test8: Test result of users current move set correctly
     */
    void testPlayerMove(){
        ToggleButton button = new ToggleButton();
        button.setId("C0");
        testView.setCurrentMove(button);
        testView.setCurrentResult(PegType.HIT);
        assertEquals("A hit!", testView.getInstructionLabel());

        button.setId("A0");
        testView.setCurrentMove(button);
        testView.setCurrentResult(PegType.MISS);
        assertEquals("A miss!", testView.getInstructionLabel());

    }

    @Test
    /*
     * Test9: Test winner being set to the user
     */
    void testWinner(){
        testView.setWinner("Player");
        assertEquals("All enemy ships sunk, You win!", testView.getInstructionLabel());

        testView.setWinner("Enemy");
        assertEquals("The enemy has sunk all your ships, You lose!", testView.getInstructionLabel());
    }
    
}
