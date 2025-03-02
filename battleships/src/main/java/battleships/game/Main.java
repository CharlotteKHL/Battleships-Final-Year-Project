package battleships.game;

/**
 * Main.
 */
public class Main {

    /**
     * Main.
     */
    public static void main(String[] args) throws InvalidGridSizeException {
        // create a new controller and runs the game
        GameModel model = new GameModel(3);
        GUIView view = GUIView.getInstance();
        GameController game = new GameController(view,model);
        game.game();
    }
}
