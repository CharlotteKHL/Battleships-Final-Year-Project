package battleships.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javafx.application.Application;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

/**
 * Controller class to handle logic of the game and changes made to the view and
 * model due to the user.
 */
public class GameController implements Runnable {

    private int round = 0;
    private AsciiGameView view;
    private GUIView view2;
    private GameModel model;
    private String ILLEGALMOVEEXCEPTION = "You have already attacked this grid space, pick another";
    private Boolean GUIView = true;
    private Boolean concurrentThreads = true;
    private List<GameModel> models = new ArrayList<GameModel>();

    /**
     * Default constructor.
     */
    public GameController() {
        if(!concurrentThreads){
            try {
                model = new GameModel(3);
            } catch (InvalidGridSizeException e) {
            }
            
            if(GUIView){
                view2 = new GUIView();
                view2.setUpdatePlayerShips(this::playerGUISetup);
                view2.setRound(this::GUIround);
            } else {
                view = new AsciiGameView();
            }
        }
    }

    /**
     * Default constructor for GUIView.
     */
    public GameController(GUIView view, GameModel model) {
        view2 = view;
        this.model = model;
        view2.setUpdatePlayerShips(this::playerGUISetup);
        view2.setRound(this::GUIround);
    }

    /**
     * Default constructor for AsciiView.
     */
    public GameController(AsciiGameView view, GameModel model) {
        GUIView = false;
        this.view = view;
        this.model = model;
    }

    public void setGUIView(Boolean GUI){
        GUIView = GUI;
    }

    public void setGUIView(GUIView view){
        view2 = view;
    }

    /**
     * Getter for view associated with GameController.
     */
    public AsciiGameView getView() {
        return view;
    }

        /**
     * Getter for view associated with GameController.
     */
    public GUIView getGUIView() {
        return view2;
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
     * Method to update the model with the ship setup on the GUI
     */
    public void playerGUISetup(){

        view2.setCurrentShip();
        Rectangle currentShip = view2.getCurrentShip();
        int[][] playerShips = view2.getPlayerShips();
        Rectangle destroyer = view2.getDestroyer();
        Rectangle submarine = view2.getSubmarine();

        // if the current placement is invalid
        if(currentShip.getFill().equals(Paint.valueOf("df8b8b"))){
            view2.changeErrorLabel(1);

        // if the user has not chosen a place on the grid but has pressed OK
        } else if ((playerShips[0][0] == 4 && currentShip == destroyer) || (playerShips[1][0] == 4 && currentShip == submarine)) {
            view2.changeErrorLabel(2);

        // if the placement of the first ship is valid
        } else if (currentShip == destroyer) {
            view2.setLabelText("Place ship 2");
            view2.changeShip();

        // if the placement of the second ship is valid
        } else {
            view2.setLabelText("All ships placed");
            view2.changeShip();
            view2.startGame();

            Ship playerDestroyer;
            Ship playerSubmarine;
            char X = (char)(playerShips[0][0] + 'A');
            char Y = (char)(playerShips[0][1] + '0');
            String start = "" + X + Y + "";
    
            switch(playerShips[0][2]){
                case 1:
                    playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
                    break;
                default:
                    playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
            }
    
            X = (char)(playerShips[1][0] + 'A');
            Y = (char)(playerShips[1][1] + '0');
            start = "" + X + Y;
            System.out.println(start);
    
            switch(playerShips[1][2]){
                case 1:
                    playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
                    break;
                default:
                    playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
            }
    
            try {
                model.updatePlayerShipGrid(playerDestroyer);
                model.updatePlayerShipGrid(playerSubmarine);
            } catch (InvalidShipPlacementException | InvalidGridSpaceException e){
                e.printStackTrace();
            }
        }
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
     * A round simulated for a GUIView. 
     * 
     * @param roundNumber The number of the round, starting from 0
     */
    public void GUIround(int roundNumber){

        boolean moveResult = false;
        String move = view2.getCurrentMove();
        try {
            moveResult = model.updatePlayerPegGrid(view2.getCurrentMove());
                if(moveResult){
                    view2.setCurrentResult(PegType.HIT);
                } else {
                    view2.setCurrentResult(PegType.MISS);
                }
        } catch (InvalidGridSpaceException e) {
            System.out.println("Please make sure your move is on the grid");
        }

        String winner = model.checkWinner();

        if(!"None".equals(winner)){
            view2.setWinner(winner);
        } else {
            String enemyMove = "";
            try {
                // currently enemy moves are hard coded to the round, attacking row by row
                switch (roundNumber) {
                    case 0:
                        model.updateEnemyPegGrid("A0");
                        enemyMove = "A0";
                        break;
                    case 1:
                        model.updateEnemyPegGrid("B0");
                        enemyMove = "B0";
                        break;
                    case 2:
                        model.updateEnemyPegGrid("C0");
                        enemyMove = "C0";
                        break;
                    case 3:
                        model.updateEnemyPegGrid("A1");
                        enemyMove = "A1";
                        break;
                    case 4:
                        model.updateEnemyPegGrid("B1");
                        enemyMove = "B1";
                        break;
                    case 5:
                        model.updateEnemyPegGrid("C1");
                        enemyMove = "C1";
                        break;
                    case 6:
                        model.updateEnemyPegGrid("A2");
                        enemyMove = "A2";
                        break;
                    case 7:
                        model.updateEnemyPegGrid("B2");
                        enemyMove = "B2";
                        break;
                    case 8:
                        model.updateEnemyPegGrid("C2");
                        enemyMove = "C2";
                        break;
                }
                view2.setEnemyMove(enemyMove);
            } catch (InvalidGridSpaceException e) {
            }

        }

    }

    /**
     * Method that runs the game.
     */
    public void game() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to battleships!");
        System.out.println();
        
        if(!GUIView){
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

    public synchronized void game(GameModel model, GUIView view){
        setup(model, view);
        System.out.println("Welcome to battleships!");
        System.out.println();
    }

    /**
     * Method to initialise enemy grid, the Model and the View.
     */
    public synchronized void setup(GameModel model, GUIView view2) {

        view2.setUpdatePlayerShips(this::playerGUISetup);
        view2.setRound(this::GUIround);

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");

        try {
            model.updateEnemyShipGrid(enemyDestroyer);
            model.updateEnemyShipGrid(enemySubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
        }

    }

    /**
     * Method to update the model with the ship setup on the GUI
     */
    public synchronized void playerGUISetup(GameModel model){

        Rectangle currentShip = view2.getCurrentShip();
        int[][] playerShips = view2.getPlayerShips();
        Ship playerDestroyer;
        Ship playerSubmarine;
        char X = (char)(playerShips[0][0] + 'A');
        char Y = (char)(playerShips[0][1] + '0');
        String start = "" + X + Y + "";

        switch(playerShips[0][2]){
            case 1:
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
                break;
            default:
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
        }

        X = (char)(playerShips[1][0] + 'A');
        Y = (char)(playerShips[1][1] + '0');
        start = "" + X + Y;

        switch(playerShips[1][2]){
            case 1:
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
                break;
            default:
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
        }

        try {
            model.updatePlayerShipGrid(playerDestroyer);
            model.updatePlayerShipGrid(playerSubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e){
            e.printStackTrace();
        }

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");

        try {
            model.updateEnemyShipGrid(enemyDestroyer);
            model.updateEnemyShipGrid(enemySubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
        }
    
    }

    /**
     * A round simulated for a GUIView. 
     * 
     * @param roundNumber The number of the round, starting from 0
     */
    public synchronized void GUIround(GameModel model){

        boolean moveResult = false;
        String move = view2.getCurrentMove();
        try {
            moveResult = model.updatePlayerPegGrid(view2.getCurrentMove());
            view2.setMoveResult(moveResult);

        } catch (InvalidGridSpaceException e) {
            System.out.println("Please make sure your move is on the grid");
        }

        String winner = model.checkWinner();
        int roundNumber = view2.getRound();

        if(!"None".equals(winner)){
            view2.setNewWinner(winner);
        } else {
            String enemyMove = "";
            try {
                // currently enemy moves are hard coded to the round, attacking row by row
                switch (roundNumber) {
                    case 1:
                        model.updateEnemyPegGrid("B0");
                        enemyMove = "B0";
                        break;
                    case 2:
                        model.updateEnemyPegGrid("C0");
                        enemyMove = "C0";
                        break;
                    case 3:
                        model.updateEnemyPegGrid("A1");
                        enemyMove = "A1";
                        break;
                    case 4:
                        model.updateEnemyPegGrid("B1");
                        enemyMove = "B1";
                        break;
                    case 5:
                        model.updateEnemyPegGrid("C1");
                        enemyMove = "C1";
                        break;
                    case 6:
                        model.updateEnemyPegGrid("A2");
                        enemyMove = "A2";
                        break;
                    case 7:
                        model.updateEnemyPegGrid("B2");
                        enemyMove = "B2";
                        break;
                    case 8:
                        model.updateEnemyPegGrid("C2");
                        enemyMove = "C2";
                        break;
                    default:
                        model.updateEnemyPegGrid("A0");
                        enemyMove = "A0";
                        break;
                }
                view2.setEnemyMoveResult(enemyMove);
            } catch (InvalidGridSpaceException e) {
            }

            winner = model.checkWinner();
            if("Enemy".equals(winner)){
                view2.setNewWinner(winner);
            }

        }

    }

    @Override
    public void run() {
        System.out.println("hi");

        int number = Integer.valueOf(Thread.currentThread().getName());
        GameModel model = models.get(number);

        if(model.getPlayerShipGrid().getShipNumber() == 0){ //if havent placed ship
            playerGUISetup(model);
        } else {
            GUIround(model);
        }
    }

    public synchronized void addModel(GameModel model){
        models.addLast(model);
    }

    public int getModelNumber(){
        return models.size();
    }

    public List<GameModel> getModels(){
        return models;
    }

}
