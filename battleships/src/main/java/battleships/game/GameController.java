package battleships.game;

import java.util.Scanner;

/**
 * Controller class to handle logic of the game and changes made to the view and model due to the user.
 */
public class GameController {
    private int round = 0;
    private AsciiGameView view;
    private GameModel model;
    private String ILLEGALMOVEEXCEPTION = "You have already attacked this grid space, pick another";

    /**
     * Default constructor.
     */
    public GameController(){}

    /**
     * Getter for view associated with GameController.
     */
    public AsciiGameView getView(){
        return view;
    }

    /**
     * Getter for Model associated with GameController.
     */
    public GameModel getModel(){
        return model;
    }

    /**
     * Method to initialise enemy grid, the Model and the View.
     */
    public void setup() {
        try {
            model = new GameModel(3);
        } catch (InvalidGridSizeException e) {}

        view = new AsciiGameView();

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");
        
        try {   
            model.updateEnemyShipGrid(enemyDestroyer);
            model.updateEnemyShipGrid(enemySubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {}

    }

    /**
     * Method to initialise the players ship grid based on user input.
     */
    public void playerSetup(Scanner input) {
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

    /**
     * Method to simulate a round of the game.
     */
    public void round(Scanner scanner) {
        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());

        try{
            switch(round){
                case 0:
                    model.updateEnemyPegGrid("A0");
                    view.setEnemyMove("A0", model.getEnemyPegGrid().checkPeg("A0"));
                    break;
                case 1:
                    model.updateEnemyPegGrid("B0");
                    view.setEnemyMove("B0", model.getEnemyPegGrid().checkPeg("B0"));
                    break;
                case 2:
                    model.updateEnemyPegGrid("C0");
                    view.setEnemyMove("C0", model.getEnemyPegGrid().checkPeg("C0"));
                    break;
                case 3:
                    model.updateEnemyPegGrid("A1");
                    view.setEnemyMove("A1", model.getEnemyPegGrid().checkPeg("A1"));
                    break;
                case 4:
                    model.updateEnemyPegGrid("B1");
                    view.setEnemyMove("B1", model.getEnemyPegGrid().checkPeg("B1"));
                    break;
                case 5:
                    model.updateEnemyPegGrid("C1");
                    view.setEnemyMove("C1", model.getEnemyPegGrid().checkPeg("C1"));
                    break;
                case 6: 
                    model.updateEnemyPegGrid("A2");
                    view.setEnemyMove("A2", model.getEnemyPegGrid().checkPeg("A2"));
                    break;
                case 7:
                    model.updateEnemyPegGrid("B2");
                    view.setEnemyMove("B2", model.getEnemyPegGrid().checkPeg("B2"));
                    break;
                case 8:
                    model.updateEnemyPegGrid("C2");
                    view.setEnemyMove("C2", model.getEnemyPegGrid().checkPeg("C2"));
                    break;
            }
        } catch (InvalidGridSpaceException e){}

        boolean invalid = true;
        while(invalid){    
            view.RoundMenu(scanner);
            String move = view.getCurrentMove();
            try{
                if(model.getPlayerPegGrid().checkPeg(move).equals(PegType.NONE)){
                    model.updatePlayerPegGrid(view.getCurrentMove());
                    view.setCurrentResult(model.getPlayerPegGrid().checkPeg(move));    
                } else {
                    throw new IllegalMoveException(ILLEGALMOVEEXCEPTION);
                }
                invalid = false;
            } catch (InvalidGridSpaceException | IllegalMoveException e){
                if(e.getClass().equals(InvalidGridSpaceException.class)){
                    System.out.println("Please make sure your move is on the grid");
                } else {
                    System.out.println(e.getMessage());
                } 
            }           
        }

        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());
        view.printCurrentResult();
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());
        round++;

    }

    /**
     * Method that runs the game.
     */
    public void game(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to battleships!");
        System.out.println();
        setup();
        playerSetup(scanner);
        System.out.println("<< Game Start >>");
        System.out.println();
        String winner = model.checkWinner();

        while("None".equals(winner)){
            System.out.println("<< Round " + (round + 1) + " >>");
            System.out.println();
            round(scanner);
            winner = model.checkWinner();
        }

        view.setWinner(winner);
        view.printWinner();
        System.out.println();
        System.out.println("<< Game End >>");
        scanner.close();

    }


}
