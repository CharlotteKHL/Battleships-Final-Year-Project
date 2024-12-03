package battleships.game;

public class GameController {
    AsciiGameView view;
    GameModel model;

    public GameController(){}

    public AsciiGameView getView(){
        return view;
    }

    public GameModel getModel(){
        return model;
    }

    public void setup() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        model = new GameModel(3);
        view = new AsciiGameView();

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");

        model.updateEnemyShipGrid(enemyDestroyer);
        model.updateEnemyShipGrid(enemySubmarine);
    }
}
