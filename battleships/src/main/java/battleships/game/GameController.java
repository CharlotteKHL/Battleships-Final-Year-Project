package battleships.game;

import java.util.Scanner;

/**
 * Controller class to handle logic of the game and changes made to the view and
 * model due to the user.
 */
public class GameController {

    private int round = 0;
    private AsciiGameView view;
    private GameModel model;
    private String ILLEGALMOVEEXCEPTION = "You have already attacked this grid space, pick another";

    /**
     * Default constructor.
     */
    public GameController() {
    }

    /**
     * Getter for view associated with GameController.
     */
    public AsciiGameView getView() {
        return view;
    }

    /**
     * Getter for Model associated with GameController.
     */
    public GameModel getModel() {
        return model;
    }

    /**
     * Method to initialise enemy grid, the Model and the View.
     */
    public void setup() {
        try {
            model = new GameModel(3);
        } catch (InvalidGridSizeException e) {
        }

        view = new AsciiGameView();
        GUIView view2 = new GUIView();
        view2.setup();

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");

        try {
            model.updateEnemyShipGrid(enemyDestroyer);
            model.updateEnemyShipGrid(enemySubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
        }

    }

    /**
     * Method to initialise the players ship grid based on user input.
     */
    public void playerSetup(Scanner input) {
        String orientation = "";
        String start = "";
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());

        while (!"H".equals(orientation) && !"V".equals(orientation)) {
            System.out.println("What orientation do you want to place your destroyer (H/V)? [==]");
            orientation = input.nextLine();
        }

        boolean invalid = true;
        while (invalid) {
            System.out.println("Where do you want to place your destroyer? [==]");
            start = input.nextLine();
            Ship playerDestroyer;

            if ("H".equals(orientation)) {
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
            } else {
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
            }

            try {
                model.updatePlayerShipGrid(playerDestroyer);
                invalid = false;
            } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
                System.out.println("Please make sure your ship stays within the grid");
            }

        }

        orientation = "";

        while (!"H".equals(orientation) && !"V".equals(orientation)) {
            System.out.println("What orientation do you want to place your submarine (H/V)? [===]");
            orientation = input.nextLine();
        }

        invalid = true;
        while (invalid) {
            System.out.println("Where do you want to place your submarine? [===]");
            start = input.nextLine();
            Ship playerSubmarine;

            if ("H".equals(orientation)) {
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
            } else {
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
            }

            try {
                model.updatePlayerShipGrid(playerSubmarine);
                invalid = false;
            } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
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
        // print the players current peg board
        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());

        boolean enemyResult = false;
        String enemyMove = "";

        try {
            // currently enemy moves are hard coded to the round, attacking row by row
            switch (round) {
                case 0:
                    enemyResult = model.updateEnemyPegGrid("A0");
                    enemyMove = "A0";
                    break;
                case 1:
                    enemyResult = model.updateEnemyPegGrid("B0");
                    enemyMove = "B0";
                    break;
                case 2:
                    enemyResult = model.updateEnemyPegGrid("C0");
                    enemyMove = "C0";
                    break;
                case 3:
                    enemyResult = model.updateEnemyPegGrid("A1");
                    enemyMove = "A1";
                    break;
                case 4:
                    enemyResult =model.updateEnemyPegGrid("B1");
                    enemyMove = "B1";
                    break;
                case 5:
                    enemyResult = model.updateEnemyPegGrid("C1");
                    enemyMove = "C1";
                    break;
                case 6:
                    enemyResult = model.updateEnemyPegGrid("A2");
                    enemyMove = "A2";
                    break;
                case 7:
                    enemyResult = model.updateEnemyPegGrid("B2");
                    enemyMove = "B2";
                    break;
                case 8:
                    enemyResult= model.updateEnemyPegGrid("C2");
                    enemyMove = "C2";
                    break;
            }
            if(enemyResult){
                view.setEnemyMove(enemyMove, PegType.HIT);
            } else {
                view.setEnemyMove(enemyMove, PegType.MISS);
            }
        } catch (InvalidGridSpaceException e) {
        }

        // ask user for their move and validate:

        boolean invalid = true;
        boolean moveResult = false;
        while (invalid) { // while the move is invalid
            view.RoundMenu(scanner);
            String move = view.getCurrentMove();
            try {
                if (model.getPlayerPegGrid().checkPeg(move).equals(PegType.NONE)) { // if the player has not tried this move yet
                    moveResult = model.updatePlayerPegGrid(view.getCurrentMove());
                    if(moveResult){
                        view.setCurrentResult(PegType.HIT);
                    } else {
                        view.setCurrentResult(PegType.MISS);
                    }
                } else {
                    throw new IllegalMoveException(ILLEGALMOVEEXCEPTION);
                }
                invalid = false;
            } catch (InvalidGridSpaceException | IllegalMoveException e) {
                if (e.getClass().equals(InvalidGridSpaceException.class)) {
                    System.out.println("Please make sure your move is on the grid");
                } else {
                    System.out.println(e.getMessage());
                }
            }
        }

        // print out the new current peg board, along with the result of the round and how the players ship grid has been affected
        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());
        view.printCurrentResult();
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());
        round++;

    }

    /**
     * Method that runs the game.
     */
    public void game() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to battleships!");
        System.out.println();
        setup();
        playerSetup(scanner);
        System.out.println("<< Game Start >>");
        System.out.println();
        String winner = model.checkWinner();

        // while no winner, keep running rounds 
        while ("None".equals(winner)) {
            System.out.println("<< Round " + (round + 1) + " >>");
            System.out.println();
            // keep running a round
            round(scanner);
            // check if there is a winner
            winner = model.checkWinner();
        }

        // let user know the winner and end the game 
        view.setWinner(winner);
        view.printWinner();
        System.out.println();
        System.out.println("<< Game End >>");
        scanner.close();

    }

}
