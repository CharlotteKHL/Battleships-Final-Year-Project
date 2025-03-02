import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.GUIView;
import battleships.game.GameController;
import battleships.game.GameModel;
import battleships.game.InvalidGridSizeException;

public class TestGUIView {

    GUIView testView;
    GameController testController;
    GameModel testModel;

    @BeforeEach
    public void setup() throws InvalidGridSizeException {
        testView = new GUIView();
        testModel = new GameModel();
        testController = new GameController(testView,testModel);
    }

    @Test
    /*
     * Test1: Test class existence;
     */
    void testConstructor(){
        GUIView view = new GUIView();
        assertNotNull(view);
    }
    
}
