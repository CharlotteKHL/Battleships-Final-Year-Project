package battleships.game;

import java.util.Scanner;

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

    public void playerSetup() {
        Scanner input = new Scanner(System.in);
        String orientation = "";
        String start = "";
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());

        while(!"H".equals(orientation) && !"V".equals(orientation)){
            System.out.println("What orientation do you want to place your destroyer (H/V)? [==]");
            orientation = input.nextLine();
        }

        boolean invalid = true;
        while(invalid){
            System.out.println("Where do you want to place your destroyer? [==]");
            start = input.nextLine();
            Ship playerDestroyer;

            if("H".equals(orientation)){
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
            } else {
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
            }
        
            try {
                model.updatePlayerShipGrid(playerDestroyer);
                invalid = false;
            } 
            catch (InvalidShipPlacementException | InvalidGridSpaceException e){
                System.out.println("Please make sure your ship stays within the grid");
            }

        }

        orientation = "";

        while(!"H".equals(orientation) && !"V".equals(orientation)){
            System.out.println("What orientation do you want to place your submarine (H/V)? [===]");
            orientation = input.nextLine();
        }

        invalid = true;
        while(invalid){
            System.out.println("Where do you want to place your submarine? [===]");
            start = input.nextLine();
            Ship playerSubmarine;

            if("H".equals(orientation)){
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
            } else {
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
            }
        
            try {
                model.updatePlayerShipGrid(playerSubmarine);
                invalid = false;
            } 
            catch (InvalidShipPlacementException | InvalidGridSpaceException e){
                System.out.println("Please make sure your ship stays within the grid");
            }

        }
    



        System.out.println("Your ship grid:");
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());

    }
}
