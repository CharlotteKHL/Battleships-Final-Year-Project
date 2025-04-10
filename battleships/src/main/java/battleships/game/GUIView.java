package battleships.game;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * A GUI View class used to interact with the user.
 */
public class GUIView extends Application {

    private Bounds[][] gridCells = new Bounds[3][3];
    private Boolean verticalShip = true;
    private Rectangle currentShip;
    private int playerShips[][] = {{4,4,1}, {4,4,1}};
    private int hitPeg = 0;
    private int missPeg = 0;
    private List<Circle> missPegs = new ArrayList<Circle>();
    private List<Polygon> hitPegs = new ArrayList<Polygon>();
    private List<Group> enemyAttacks = new ArrayList<Group>();
    private ToggleButton currentMove;
    private int round = 0;
    private List<GameModel> models = new ArrayList<GameModel>();
    private static GameController controller;
    private Stage activeStage;
    private int windowNumber = -1;
    private boolean moveResult = false;
    private String enemyMove = "";
    private String winner = "None";
    private static Scene scene;
    private Stage player1;
    private Stage player2;

    /*
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    * FXML variables start here
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    */

    @FXML
    private Text win;
    @FXML
    private Text loss;
    @FXML
    private Circle O1;
    @FXML
    private Circle O2;
    @FXML
    private Circle O3;
    @FXML
    private Circle O4;
    @FXML
    private Circle O5;
    @FXML
    private Circle O6;
    @FXML
    private Circle O7;
    @FXML
    private Circle O8;
    @FXML
    private Circle O9;
    @FXML
    private Polygon X1;
    @FXML
    private Polygon X2;
    @FXML
    private Polygon X3;
    @FXML
    private Polygon X4;
    @FXML
    private Polygon X5;
    @FXML
    private Polygon X6;
    @FXML
    private Polygon X7;
    @FXML
    private Polygon X8;
    @FXML
    private Polygon X9;
    @FXML
    private Button attackButton;
    @FXML
    private Button confirmButton;
    @FXML
    private Rectangle destroyer;
    @FXML
    private Label errorLabel;
    @FXML
    private GridPane grid;
    @FXML
    private ToggleButton horizontalButton;
    @FXML
    private Label label;
    @FXML
    private Label instructionLabel;
    @FXML
    private Rectangle submarine;
    @FXML
    private ToggleButton verticalButton;
    @FXML
    private ToggleButton A0;
    @FXML
    private ToggleButton A1;
    @FXML
    private ToggleButton A2;
    @FXML
    private ToggleButton B0;
    @FXML
    private ToggleButton B1;
    @FXML
    private ToggleButton B2;
    @FXML
    private ToggleButton C0;
    @FXML
    private ToggleButton C1;
    @FXML
    private ToggleButton C2;
    @FXML
    private Group enemyAttack;
    @FXML
    private Group enemyAttack1;
    @FXML
    private Group enemyAttack2;
    @FXML
    private Group enemyAttack3;
    @FXML
    private Group enemyAttack4;
    @FXML
    private Group enemyAttack5;
    @FXML
    private Group enemyAttack6;
    @FXML
    private Group enemyAttack7;
    @FXML
    private Group enemyAttack8;
    @FXML
    private Line line1;
    @FXML
    private Line line2;
    @FXML
    private Label updateLabel;
    @FXML
    private Button multiplayerButton;

    /*
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     * Getters for fields start here
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     */

    /**
     * Getter for the current round number.
     * 
     * @return the round number starting at 0
     */
    public int getRound(){
        return round;
    }

    /**
     * Getter for the player ships placement.
     * 
     * @return The integer grid, with the each row representing the X,Y and orientation of each ship, with 1 = vertical
     */
    public synchronized int[][] getPlayerShips(){
        return playerShips;
    }

    /**
     * Getter for the node on the GUI that represents the grid.
     * 
     * @return The node that represents the grid
     */
    public synchronized GridPane getGrid(){
        return this.grid;
    }

    /**
     * Getter for the instruction label. 
     * 
     * @return The text in the instruction label
     */
    public synchronized String getInstructionLabel(){
        return instructionLabel.getText();
    }

    /**
     * Getter for the text in the error label.
     * 
     * @return The text currently in the error label
     */
    public synchronized String getErrorLabel(){
        return errorLabel.getText();
    }

    /**
     * Getter for the users current move.
     * 
     * @return The current move in terms of grid space, e.g. "A0"
     */
    public synchronized String getCurrentMove(){
        return currentMove.getId();
    }

    /**
     * Getter for the verticality of the current ship.
     * 
     * @return True if the ship is vertical
     */
    public synchronized Boolean getVertical(){
        return verticalShip;
    }

    /**
     * Getter for the current ship being placed.
     * 
     * @return The current ship being placed, destroyer first then submarine
     */
    public synchronized Rectangle getCurrentShip(){
        return currentShip;
    }

    /**
     * Getter for the destroyer ship node.
     * 
     * @return The rectangle representing the destroyer
     */
    public synchronized Rectangle getDestroyer(){
        return destroyer;
    }

    /**
     * Getter for the submarine ship node.
     * 
     * @return The rectangle representing the submarine
     */
    public synchronized Rectangle getSubmarine(){
        return submarine;
    }

    /**
     * Getter for the text currently in Label.
     * 
     * @return The text in Label.
     */
    public synchronized String getLabelText(){
        return label.getText();
    }

    /**
     * Getter for the label updated with the enemy move.
     * 
     * @return The text in the update label
     */
    public synchronized String getUpdateLabel(){
        return updateLabel.getText();
    }

    /*
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     * Setters for fields start here
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     */

     /**
      * Setter to add a round.
      */
    public synchronized void addRound(){
        round++;
    }

    /**
     * Setter for the users current move.
     */
    public synchronized void setCurrentMove(ToggleButton button){
        currentMove = button;
    }

    /**
     * Setter for vertical field.
     */
    public synchronized void setVertical(Boolean vertical){
        this.verticalShip = vertical;
    }

    /**
     * Setter for the grid representing the players ships.
     * 
     * @param ships The grid with each ships information included, representing the X,Y and orientation of each ship, with 1 = vertical
     */
    public synchronized void setPlayerShips(int[][] ships){
        playerShips = ships;
    }
    
    /**
     * Setter for the current result of the players most recent move.
     * 
     * @param result True if a HIT, false if MISS
     */
    public void setMoveResult(Boolean result){
        moveResult = result;
    }

    /**
     * Setter for the enemies current move according to the round.
     * 
     * @param move The string representing the gridspace the enemy has attacked this round, e.g. "A0"
     */
    public void setEnemyMoveResult(String move) {
        enemyMove = move;
    }

    /**
     * Setter for a new winner if either the player or enemy as won.
     * 
     * @param winner The name of the winner, "Player" or "Enemy"
     */
    public void setNewWinner(String winner) {
        this.winner = winner;
    }
    
    /**
     * Setter for the method run when the OK button is pressed.
     * 
     * @param method The method to be ran when the OK button is pressed
    */
    public synchronized void setUpdatePlayerShips(Runnable method){
        confirmButton.setOnAction(event -> method.run());
    }

    /** 
     * Setter for the method run when the attack button is pressed. 
     * 
     * @param method The method to be ran when the attack button is pressed
    */
    public synchronized void setRound(Consumer<GameModel> method){
        attackButton.setOnAction(event -> method.accept(models.get(Integer.parseInt((Thread.currentThread().getName())))));
    }

    /*
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     * Event handlers start here
     * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
     */

    /**
     * Event handler for player clicking on the grid to place their ship.
     * 
     * @param event The player clicking on the grid
     */
    public synchronized void showShip(MouseEvent event){
        if(!label.getText().equals("All ships placed")){
            setCurrentShip();
            showCurrentShip(event);
        }
    }

    /**
     * Event handler to update the players scores when the primary window is hovered over by the mouse.
     * 
     * @param event The mouse hovering over the primary "Game" window
     */
    public void updateScore(MouseEvent event) {
        win.setText(String.valueOf(controller.getWins()));
        loss.setText(String.valueOf(controller.getLosses()));

        if(multiplayerButton.isDisabled()){
            if(!(player1.isShowing() || player2.isShowing())){
                multiplayerButton.setDisable(false);
            }
        }
    }
    
    /**
     * Event handler for player pressing the OK button to place a ship. Creates a thread to update corrosponding models once both ships are placed correctly.
     * 
     * @throws InvalidGridSizeException If a new models is created with an invalid size (larger than 10 or smaller than 3)
     */
    @FXML
    private void updateModel() throws InvalidGridSizeException {

        if(controller == null){
            controller = (GameController) activeStage.getUserData();
        }

        System.out.println(controller);

        if(!(activeStage.getTitle().equals("Player 1") || activeStage.getTitle().equals("Player 2"))){
            if(!controller.isViewAdded(Integer.parseInt(activeStage.getTitle()))){
                controller.addView(this);
            }
        }

        setCurrentShip();

        // if the user has not chosen a place on the grid but has pressed OK
        if ((playerShips[0][0] == 4 && currentShip == destroyer) || (playerShips[1][0] == 4 && currentShip == submarine) || (!submarine.isVisible() && (destroyer.getOpacity() == 1)) || (!submarine.isVisible() && !destroyer.isVisible())) {
            changeErrorLabel(2);

        // if the current placement is invalid
        } else if(currentShip.getFill().equals(Paint.valueOf("df8b8b"))){
            changeErrorLabel(1);
            
        // if the placement of the first ship is valid
        } else if (currentShip == destroyer) {
            setLabelText("Place ship 2");
            changeShip();

        // if the placement of the second ship is valid
        } else {

            if(activeStage.getTitle().equals("Player 1") || activeStage.getTitle().equals("Player 2")){
                controller = (GameController) activeStage.getUserData();
                controller.playerGUISetup();
                Thread setupThread = new Thread(controller);
                setupThread.start();
                
                while(setupThread.isAlive()){}

                startGame();

            } else {
                while (Integer.parseInt(activeStage.getTitle())+1 > controller.getModelNumber()){
                    GameModel newModel = new GameModel(3);
                    this.models.add(newModel);
                    controller.addModel(newModel);
                    System.out.println("Number of models: " + controller.getModelNumber());
                }
    
                setLabelText("All ships placed");
                changeShip();
                startGame();
                    
                System.out.println(activeStage.getTitle());
                Thread thread = new Thread(controller, activeStage.getTitle());
                thread.start();
            }

        }
    }


    /**
     * Event handler for player pressing the Attack button. Creates a thread to update corrosponding models with the Players and Enemies move.
     * 
     * @param event The Attack button being pressed
     */
    @FXML
    public void attackRound(ActionEvent event){
        controller.setGUIView(this);

        Thread thread = new Thread(controller, activeStage.getTitle());
        thread.start();

        System.out.println(controller);

        while(thread.isAlive()){}

        if(moveResult){
            setCurrentResult(PegType.HIT);
        } else {
            setCurrentResult(PegType.MISS);
        }

        setEnemyMove(enemyMove);
        System.out.println(enemyMove);
        round++;
        if(!winner.equals("None")){
            setWinner(winner);
        }
    }

    /**
     * Event handler for when the player clickes the "Start new game" button on the primary window. Opens a new window and starts a new game, passing the controller object to be used.
     */
    @FXML
    public void startNewGame() {
        windowNumber++;

        Parent root;
        try {  
            root = FXMLLoader.load(getClass().getResource("GUI.fxml"));
            Stage stage = new Stage();
            stage.setTitle(String.valueOf(windowNumber));
            stage.setUserData(controller);
            stage.setScene(new Scene(root, 1000, 552));
            stage.show();
        }
        catch (IOException e) {
        }
    }

    /**
     * Event handler for when the vertical button is toggled, rotates the ship to place vertically.
     * 
     * @param event Vertical button is toggled
     */
    public synchronized void vertical(ActionEvent event) {
        setCurrentShip();
        currentShip.setVisible(false);
        verticalShip = true;
        horizontalButton.setSelected(false);
        currentShip.setRotate(0);
        errorLabel.setVisible(false);
    }

    /**
     * Event handler for when the horizontal button is toggled, rotates the ship to place horizontally.
     * 
     * @param event Horizontal button is toggled
     */
    public synchronized void horizontal(ActionEvent event) {
        setCurrentShip();
        currentShip.setVisible(false);
        verticalShip = false;
        verticalButton.setSelected(false);
        currentShip.setRotate(-90);
        errorLabel.setVisible(false);
    }

    /**
     * Event handler for when the user clicks on a space on the attack grid, unselects all other buttons.
     * 
     * @param event A space on the grid is toggled
     */
    public synchronized void showCurrentPeg(ActionEvent event) {

        // unselect all other spaces
        A0.setSelected(false);
        A1.setSelected(false);
        A2.setSelected(false);
        B0.setSelected(false);
        B1.setSelected(false);
        B2.setSelected(false);
        C0.setSelected(false);
        C1.setSelected(false);
        C2.setSelected(false);

        ToggleButton currentButton = (ToggleButton) event.getSource();
        currentButton.setSelected(true);
        attackButton.setVisible(true);
        attackButton.setDisable(false);
        // sets current space selected as the current move
        currentMove = currentButton;
    }

    /**
     * Event handler for when the user clicks on the 'Start multiplayer ame' button.
     * 
     * @param event Start multiplayer game button is pressed
     */
    @FXML
    public void startMultiplayerGame(ActionEvent event) {

        Parent root;
        Parent root2;
        
        GameController one = new GameController();
        GameController two = new GameController();

        one.setMultiplayer(true);
        two.setMultiplayer(true);

        one.setEnemy(two);
        two.setEnemy(one);
        System.out.println(one);
        System.out.println(two);

        try {  
            root = FXMLLoader.load(getClass().getResource("GUI.fxml"));
            Stage stage = new Stage();
            stage.setUserData(one);
            this.player1 = stage;
            stage.setTitle("Player 1");
            stage.setScene(new Scene(root, 1000, 552));

            root2 = FXMLLoader.load(getClass().getResource("GUI.fxml"));
            Stage stage2 = new Stage();
            stage2.setUserData(two);
            this.player2 = stage2;
            stage2.setTitle("Player 2");
            stage2.setScene(new Scene(root2, 1000, 552));

            player1.show();
            player2.show();

            multiplayerButton.setDisable(true);    
        }
        catch (IOException e) {
        }

    }


    /*
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    * Methods start here
    * /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    */

    /**
     * Method to update fields for the current window that is interacted with.
     */
    public synchronized void setCurrentWindow(){
        activeStage = (Stage) confirmButton.getScene().getWindow();
        controller.setGUIView(this);

        if(activeStage.getTitle().equals("Player 1") || activeStage.getTitle().equals("Player 2") ){
            controller = (GameController) activeStage.getUserData();
        } else if(Integer.parseInt(activeStage.getTitle()) < models.size()-1){
            GameModel currentModel = models.get(Integer.parseInt(activeStage.getTitle()));
            round = currentModel.getPlayerPegGrid().getPegNumber();
        }
    }

    /**
     * Method to change text in Label label, used to tell what ship the user is currently placing.
     * 
     * @param string The text to change the Label to show
     */
    public synchronized void setLabelText(String string){
        label.setText(string);
    }

    /**
     * Method that ends the game and announces the winner to the player.
     * 
     * @param winner The name of the winner, "Enemy" or "Player"
     */
    public synchronized void setWinner(String winner){
        if(winner.equals("Player")){
            instructionLabel.setText("All enemy ships sunk, You win!"); 

        } else {
            Paint errorColour = Paint.valueOf("#e95151"); 
            instructionLabel.setTextFill(errorColour);
            instructionLabel.setText("The enemy has sunk all your ships, You lose!"); 
        }

        attackButton.setDisable(true);
        A0.setDisable(true);
        A1.setDisable(true);
        A2.setDisable(true);
        B0.setDisable(true);
        B1.setDisable(true);
        B2.setDisable(true);
        C0.setDisable(true);
        C1.setDisable(true);
        C2.setDisable(true);

    }

    /**
     * Method to change the error label to the appropriate message and center the label.
     * 
     * @param error The error to display; 1 = out of bounds, 2 = overlapping ships, 3 = ship placement not chosen
     */
    public synchronized void changeErrorLabel(int error){

        switch(error){
            case 1 -> {
                errorLabel.setText("The ship is out of bounds,\n re-place it within the water");
        
                // if there is an overlap when placing the second ship
                if(checkOverlap() && currentShip == submarine){
                    errorLabel.setText("A ship is already placed here, \nchoose another place");
                }
            }
            case 2 -> errorLabel.setText("Click on the grid to place your ship");
        }
        errorLabel.setVisible(true);
    }

    /**
     * Method to change currentShip being placed from the first ship, destroyer, to the second, submarine.
     */
    public synchronized void changeShip(){
        horizontalButton.setSelected(false);
        verticalButton.setSelected(true);
        verticalShip = true;
        currentShip.setOpacity(1);
        currentShip = submarine;
        line1.setVisible(true);
    }

    /**
     * Method for finding where on the grid the player has clicked and showing the ship accordingly.
     * 
     * @param event The player clicking on the grid
     */
    public synchronized void showCurrentShip(MouseEvent event) {

        // intitialise boundaries for all parts of the grid
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                gridCells[i][j] = grid.getCellBounds(i, j);
            }
        }

        // hide error label and reset colour of ship to grey
        errorLabel.setVisible(false);
        currentShip.setFill(Paint.valueOf("969696"));
        
        for(int i = 0; i < gridCells.length; i++){
            for(int j = 0; j < gridCells.length; j++){
                
                // check if mouse click is within the current cell in the grid 
                if(gridCells[i][j].contains(event.getX(), event.getY())){

                    // check if current ship is vertical
                    if(verticalShip){
                        // moves head of ship to where user has clicked
                        currentShip.setX(gridCells[i][j].getMinX() - 166);
                        currentShip.setY(gridCells[i][j].getMinY());
                        // sets coordinates for the current ship and checks if a valid placement, if not ship colour is made red
                        if(currentShip == destroyer){
                            playerShips[0][0] = i;
                            playerShips[0][1] = j;
                            playerShips[0][2] = 1;
                            if(j == 2){
                                currentShip.setFill(Paint.valueOf("df8b8b"));
                            }
                        } else {
                            playerShips[1][0] = i;
                            playerShips[1][1] = j;
                            playerShips[1][2] = 1;
                            if(j != 0 || checkOverlap()){
                                currentShip.setFill(Paint.valueOf("df8b8b"));
                            }
                        }
                        
                    } else {
                        if(currentShip == destroyer){
                            destroyer.setX(gridCells[i][j].getMinX() - 125);
                            destroyer.setY(gridCells[i][j].getMinY() - 45);
                            playerShips[0][0] = i;
                            playerShips[0][1] = j;
                            playerShips[0][2] = 0;
                            if(i == 2){
                                destroyer.setFill(Paint.valueOf("df8b8b"));
                            }
                        } else {
                            submarine.setX(gridCells[i][j].getMinX() - 83);
                            submarine.setY(gridCells[i][j].getMinY() - 80);
                            playerShips[1][0] = i;
                            playerShips[1][1] = j;
                            playerShips[1][2] = 0;
                            if(i != 0 || checkOverlap()){
                                currentShip.setFill(Paint.valueOf("df8b8b"));
                            }
                        }
                      
                    }
                    // shows user what the ship would look like if placed where clicked
                    currentShip.setVisible(true);

                }
            }
        }


    }

    /**
     * Method to check if the second ship placed overlaps with the ship already placed by the player.
     * 
     * @return True if the new ship overlaps with the already placed ship
     */
    public synchronized Boolean checkOverlap(){
        if(verticalShip){
            // if first ship vertical
            if(playerShips[0][2] == 1){
                return (playerShips[0][0] == playerShips[1][0] && playerShips[1][1] <= playerShips[0][1] + 1);
            } else {
                return (playerShips[0][0] == playerShips[1][0] || playerShips[0][0] + 1 == playerShips[1][0]);
            }
        } else {
            if(playerShips[0][2] == 1){
                return (playerShips[0][1] == playerShips[1][1] || playerShips[0][1] + 1 == playerShips[1][1]);
            } else {
                return (playerShips[0][1] == playerShips[1][1] && playerShips[0][1] <= playerShips[0][0] + 1);
            }
        }
    }

    /**
     * Method to set the currentShip to what ship is being placed.
     */
    public synchronized void setCurrentShip(){
        if(label.getText().equals("Place ship 1")){
            currentShip = destroyer;
        } else {
            currentShip = submarine;
        }
    }

    /**
     * Method to hide all UI associated with the player placing ships during setup.
     */
    public synchronized void startGame(){

        confirmButton.setVisible(false);
        verticalButton.setVisible(false);
        horizontalButton.setVisible(false);
        line2.setVisible(true);

        A0.setMouseTransparent(false);
        A1.setMouseTransparent(false);
        A2.setMouseTransparent(false);
        B0.setMouseTransparent(false);
        B1.setMouseTransparent(false);
        B2.setMouseTransparent(false);
        C0.setMouseTransparent(false);
        C1.setMouseTransparent(false);
        C2.setMouseTransparent(false);
        instructionLabel.setVisible(true);
    }

    /**
     * Method to present the enemy move on the GUI to the user.
     * 
     * @param move The space on the grid the enemy has attacked
     */
    public synchronized void setEnemyMove(String move){
        Group attackedSpace = enemyAttacks.get(round);
        int X = move.charAt(0) - 'A';
        int Y = move.charAt(1) - '0';
        attackedSpace.setTranslateX(X*83);
        attackedSpace.setTranslateY(Y*83);
        attackedSpace.setVisible(true);
        updateLabel.setText("The enemy has attacked " + move);
    }

    /**
     * Method to present the users most recent move on the GUI to the user.
     * 
     * @param result The result of the current move, this is a hit or miss on the enemy ship
     */
    public synchronized void setCurrentResult(PegType result){
        int X;
        int Y;
        currentMove.setMouseTransparent(true);
        currentMove.setDisable(true);
        System.out.println(result);

        switch(result){
            case HIT -> {
                Polygon currentPolygon = hitPegs.get(hitPeg);
                X = currentMove.getId().charAt(0) - 'A';
                Y = currentMove.getId().charAt(1) - '0';
                currentPolygon.setTranslateX((X-1)*83);
                currentPolygon.setTranslateY((Y-1)*83);
                currentPolygon.setVisible(true);
                hitPeg++;
                instructionLabel.setText("A hit!");
            }
            default -> {
                Circle currentCircle = missPegs.get(missPeg);
                X = currentMove.getId().charAt(0) - 'A';
                Y = currentMove.getId().charAt(1) - '0';
                currentCircle.setTranslateX((X-1)*83);
                currentCircle.setTranslateY((Y-1)*83);
                currentCircle.setVisible(true);
                missPeg++;
                instructionLabel.setText("A miss!");
            }
        }

        attackButton.setDisable(true);
    }

    /**
     * Method to set primary stage and show to user.
     */
    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("primary.fxml"));
        scene = new Scene(root, 438, 355);
        stage.setTitle("Game");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Method that runs when a new window is showed.
     */
    @FXML
    void initialize() {  

        instance = this;
        hitPegs.add(X1);
        hitPegs.add(X2);
        hitPegs.add(X3);
        hitPegs.add(X4);
        hitPegs.add(X5);
        hitPegs.add(X6);
        hitPegs.add(X7);
        hitPegs.add(X8);
        hitPegs.add(X9);

        missPegs.add(O1);
        missPegs.add(O2);
        missPegs.add(O3);
        missPegs.add(O4);
        missPegs.add(O5);
        missPegs.add(O6);
        missPegs.add(O7);
        missPegs.add(O8);
        missPegs.add(O9);

        enemyAttacks.add(enemyAttack);
        enemyAttacks.add(enemyAttack1);
        enemyAttacks.add(enemyAttack2);
        enemyAttacks.add(enemyAttack3);
        enemyAttacks.add(enemyAttack4);
        enemyAttacks.add(enemyAttack5);
        enemyAttacks.add(enemyAttack6);
        enemyAttacks.add(enemyAttack7);
        enemyAttacks.add(enemyAttack8);

    }

    private static volatile GUIView instance = null;
  
    /**
     * **
     * This is a Singleton View constructed by the JavaaFX Thread and made available through this
     * method.
     * 
     * Code below is acredited to Dave Cohen (d.cohen@rhul.ac.uk) from the Royal Holloway course CS2800.
     * 
     * @author Dave Cohen (d.cohen@rhul.ac.uk)
     * @author modified by Charlotte Lam
     * 
     * @return The single object representing this view
     */
    public static synchronized GUIView getInstance() {
      if (instance == null) {
        new Thread(() -> Application.launch(GUIView.class)).start();
        // Wait until the instance is ready since initialize has executed.
        while (instance == null) {// empty body
        }
      }

      instance.newController();
  
      return instance;
    }

    /**
     * Method to initialise the controller by the first stage, to be used by all other stages.
     */
    public void newController(){
        controller = new GameController();
    }

}
