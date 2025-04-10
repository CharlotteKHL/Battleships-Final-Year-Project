package battleships.game;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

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
    private Boolean multiplayer = false;
    private GameController enemy;
    private List<GameModel> models = new ArrayList<GameModel>();
    private List<GUIView> views = new ArrayList<GUIView>();
    private int losses = 0;
    private int wins = 0;
    private String winner = "None";
    private final String[][] enemyShips = {
        {"B0","A0"}, {"B1","A0"}, {"C0","A0"}, {"C1","A0"}, // vertical submarine + vertical destroyer
        {"A0","B0"}, {"A1","B0"}, {"C0","B0"}, {"C1","B0"},
        {"A0","C0"}, {"A1","C0"}, {"B0","C0"}, {"B1","C0"},
        {"A1","A0"}, {"A2","A0"}, {"B1","A0"}, {"B2","A0"}, // horizontal submarine + horizontal destroyer
        {"A0","A1"}, {"B0","A1"}, {"A2","A1"}, {"B2","A1"},
        {"A0","A2"}, {"A1","A2"}, {"B0","A2"}, {"B1","A2"},

        {"B0","A0"}, {"B1","A0"}, {"B2","A0"},              // vertical submarine + horizontal destroyer
        {"A0","C0"}, {"A1","C0"}, {"A2","C0"}, 
        {"A1","A0"}, {"B1","A0"}, {"C1","A0"},              // horizontal submarine + vertical destroyer
        {"A0","A2"}, {"B0","A2"}, {"C0","A2"}
    };
    private final String[] player2Ships = {"0", "0"};
    private Queue<String> communicationQueue = new LinkedList<>();
    private int recievedShips = 0;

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
     * Setter to turn multiplayer conditions off or on for this controller.
     * 
     * @param enemy The controller for the enemies game.
     */
    public void setEnemy(GameController enemy){
        this.enemy = enemy;
        try {
            model = new GameModel(3);
        } catch (InvalidGridSizeException ex) {
        }
    }

    /**
     * Setter to turn multiplayer conditions off or on for this controller.
     * 
     * @param condition True if multiplayer is enabled, false if not
     */
    public void setMultiplayer(Boolean condition){
        this.multiplayer = condition;
    }

    /**
     * Getter for the controller for the enemies game.
     */
    public GameController getEnemy(){
        return enemy;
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
     * Getter for the number of games the player has won.
     * 
     * @return The number of games the player has won
     */
    public int getWins(){
        return wins;
    }

    /**
     * Getter for the number of games the player has lost.
     * 
     * @return The number of games the player has lost
     */
    public int getLosses(){
        return losses;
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

        if(multiplayer){
            try {
                shipsAdd(start + playerShips[0][2]);
            } catch (InterruptedException e) {
            }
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

        if(multiplayer){
            try {
                shipsAdd(start + playerShips[1][2]);
            } catch (InterruptedException e) {
            }
        }

        try {
            model.updatePlayerShipGrid(playerDestroyer);
            model.updatePlayerShipGrid(playerSubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e){
            e.printStackTrace();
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
     * Method to simulate a round for a GUIView. 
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
     * Method that runs the game, used to manually run a game.
     */
    public void game() {
        System.out.println("Welcome to battleships!");
        System.out.println();
        
        if(!GUIView){
            try (Scanner scanner = new Scanner(System.in)) {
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
            }
        }

    }

    /*
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    * Code for concurrent games below
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    */

    /**
     * Method to add a new model when a new game is started.
     * 
     * @param model The new model to be tracked
     */
    public synchronized void addModel(GameModel model){
        models.addLast(model);
    }

    /**
     * Method to add a new view when a new game is started.
     * 
     * @param model The new view to be tracked
     */
    public synchronized void addView(GUIView view){
        views.addLast(view);
    }

    /**
     * Check if a specified view is added.
     * 
     * @return True if the specified view is being tracked
     */
    public boolean isViewAdded(int viewNumber){
        if(views.size() <= viewNumber){
            return false;
        } else if(views.get(viewNumber) == null){
            return false;
        }
        return true;
    }

    /**
     * Getter for the number of models currently tracked.
     * 
     * @return The number of models currently tracked, as the size of the models array
     */
    public int getModelNumber(){
        return models.size();
    }

    /**
     * Getter for the list of models currently tracked.
     * 
     * @return The list of models currently tracked
     */
    public List<GameModel> getModels(){
        return models;
    }

    /**
     * Method to update the model with the ship setup on the GUI, as well as initialise enemy ships. Used by threads.
     * 
     * @param model The corrosponding game model to the current game to be updated
     */
    public void playerGUISetup(GameModel model){

        int threadNumber = Integer.valueOf(Thread.currentThread().getName());
        int[][] playerShips = views.get(threadNumber).getPlayerShips();
        Ship playerDestroyer;
        Ship playerSubmarine;
        char X = (char)(playerShips[0][0] + 'A');
        char Y = (char)(playerShips[0][1] + '0');
        String start = "" + X + Y + "";

        playerDestroyer = switch (playerShips[0][2]) {
            case 1 -> new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
            default -> new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
        };

        X = (char)(playerShips[1][0] + 'A');
        Y = (char)(playerShips[1][1] + '0');
        start = "" + X + Y;

        playerSubmarine = switch (playerShips[1][2]) {
            case 1 -> new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
            default -> new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
        };

        try {
            model.updatePlayerShipGrid(playerDestroyer);
            model.updatePlayerShipGrid(playerSubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e){
        }

        Random number = new Random();
        Ship enemySubmarine;
        Ship enemyDestroyer;
        
        long startTime = System.currentTimeMillis();
        int randomStart = number.nextInt(36);   // chooses random combination of starting places for enemy ships out of all possible combinations
        String[] enemyStarts = enemyShips[randomStart];

        if(randomStart <= 11){              // vertical destroyer and submarine
            
            enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, enemyStarts[0]);
            enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, enemyStarts[1]);

        } else if (randomStart <= 23) {     // horizontal destroyer and submarine
            
            enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, enemyStarts[0]);
            enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, enemyStarts[1]);

        } else if (randomStart <= 29){      // horizontal destroyer and vertical submarine
            
            enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, enemyStarts[0]);
            enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, enemyStarts[1]);
            
        } else {                            // vertical destroyer and horizontal submarine
            
            enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, enemyStarts[0]);
            enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, enemyStarts[1]);

        }

        System.out.println("Destroyer: " + enemyStarts[0]);
        System.out.println("Submarine: " + enemyStarts[1]);

        try {
            model.updateEnemyShipGrid(enemyDestroyer);
            model.updateEnemyShipGrid(enemySubmarine);
        } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {
            e.printStackTrace();
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Time: " + (endTime-startTime));
    }

    /**
     * Method to simulate a round for a GUIView. Used by threads.
     * 
     * @param model The corrosponding game model to the current game to be updated with the round results
     */
    public synchronized void GUIround(GameModel model){

        boolean moveResult;
        int threadNumber = Integer.valueOf(Thread.currentThread().getName());
        GUIView view = views.get(threadNumber);

        try {
            moveResult = model.updatePlayerPegGrid(view.getCurrentMove());
            view.setMoveResult(moveResult);

        } catch (InvalidGridSpaceException e) {
            System.out.println("Please make sure your move is on the grid");
        }

        this.winner = model.checkWinner();
        this.round = view.getRound();

        if(!"None".equals(winner)){
            wins++;
            System.out.println("Win");
            view.setNewWinner(winner);
        } else {
            String enemyMove;
            try {
                // currently enemy moves are hard coded to the round, attacking row by row
                switch (round) {
                    case 1 -> {
                        model.updateEnemyPegGrid("B0");
                        enemyMove = "B0";
                    }
                    case 2 -> {
                        model.updateEnemyPegGrid("C0");
                        enemyMove = "C0";
                    }
                    case 3 -> {
                        model.updateEnemyPegGrid("A1");
                        enemyMove = "A1";
                    }
                    case 4 -> {
                        model.updateEnemyPegGrid("B1");
                        enemyMove = "B1";
                    }
                    case 5 -> {
                        model.updateEnemyPegGrid("C1");
                        enemyMove = "C1";
                    }
                    case 6 -> {
                        model.updateEnemyPegGrid("A2");
                        enemyMove = "A2";
                    }
                    case 7 -> {
                        model.updateEnemyPegGrid("B2");
                        enemyMove = "B2";
                    }
                    case 8 -> {
                        model.updateEnemyPegGrid("C2");
                        enemyMove = "C2";
                    }
                    default -> {
                        model.updateEnemyPegGrid("A0");
                        enemyMove = "A0";
                    }
                }
                view.setEnemyMoveResult(enemyMove);
            } catch (InvalidGridSpaceException e) {
            }

            winner = model.checkWinner();
            if("Enemy".equals(winner)){
                view.setNewWinner(winner);
                losses++;
            }

        }

    }

    public synchronized String getShips() throws InterruptedException {
        notifyAll();
        while(communicationQueue.isEmpty()){
            wait();
        }
        return communicationQueue.remove();
    }

    public synchronized void shipsAdd(String move) throws InterruptedException {
        communicationQueue.add(move);
        notifyAll();
    }

    /**
     * The method threads run when updating the model.
     */
    @Override
    public void run() {
        System.out.println();
        System.out.println("Current thread: " + Thread.currentThread().getName());
        System.out.println("Current controller: " + this);
        System.out.println("Current view: " + view2);

        if(multiplayer){
            while(recievedShips < 2){
                try {
                    player2Ships[0] = enemy.getShips();
                    player2Ships[1] = enemy.getShips();
                    recievedShips += 2;
                } catch (InterruptedException ex) {
                }
            }

            System.out.println(player2Ships[0]);
            System.out.println(player2Ships[1]);

            Ship enemySubmarine;
            Ship enemyDestroyer;

            enemyDestroyer = switch (player2Ships[0].substring(2)) {
                case "1" -> new Ship(ShipType.DESTROYER, Orientation.VERTICAL, player2Ships[0].substring(0,2));
                default -> new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, player2Ships[0].substring(0,2));
            };
            
            enemySubmarine = switch (player2Ships[1].substring(2)) {
                case "1" -> new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, player2Ships[1].substring(0,2));
                default -> new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, player2Ships[1].substring(0,2));
            };

            try {
                model.updateEnemyShipGrid(enemyDestroyer);
                model.updateEnemyShipGrid(enemySubmarine);
            } catch (InvalidShipPlacementException | InvalidGridSpaceException e) {}

        } else {
            int number = Integer.valueOf(Thread.currentThread().getName());
            GameModel model = models.get(number);
    
            System.out.println("Current model: " + model);
    
            if(model.getPlayerShipGrid().getShipNumber() == 0){ //if havent placed ship
                playerGUISetup(model);
            } else {
                GUIround(model);
            }
        }

    }

}

