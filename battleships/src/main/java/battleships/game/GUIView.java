package battleships.game;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javafx.application.Application;
import javafx.application.Platform;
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
import javafx.scene.layout.Pane;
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
    private Label placeLabel1;

    @FXML
    private Label placeLabel2;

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

    /**
     * Getter for the player ships placement.
     * 
     * @return The integer grid, with the each row representing the X,Y and orientation of each ship, with 1 = vertical
     */
    public int[][] getPlayerShips(){
        return playerShips;
    }

    /**
     * Getter for the node on the GUI that represents the grid.
     * 
     * @return The node that represents the grid
     */
    public GridPane getGrid(){
        return this.grid;
    }

    /**
     * Getter for the instruction label. 
     * 
     * @return The text in the instruction label
     */
    public String getInstructionLabel(){
        return instructionLabel.getText();
    }

    /**
     * Getter for the text in the error label.
     * 
     * @return The text currently in the error label
     */
    public String getErrorLabel(){
        return errorLabel.getText();
    }

    /**
     * Getter for the users current move.
     * 
     * @return The current move in terms of grid space, e.g. "A0"
     */
    public String getCurrentMove(){
        return currentMove.getId();
    }

    /**
     * Setter for the users current move.
     */
    public void setCurrentMove(ToggleButton button){
        currentMove = button;
    }

    /**
     * Setter for vertical field.
     */
    public void setVertical(Boolean vertical){
        this.verticalShip = vertical;
    }

    /**
     * Getter for the verticality of the current ship.
     * 
     * @return True if the ship is vertical
     */
    public Boolean getVertical(){
        return verticalShip;
    }

    /**
     * Getter for the current ship being placed.
     * 
     * @return The current ship being placed, destroyer first then submarine
     */
    public Rectangle getCurrentShip(){
        return currentShip;
    }

    /**
     * Getter for the destroyer ship node.
     * 
     * @return The rectangle representing the destroyer
     */
    public Rectangle getDestroyer(){
        return destroyer;
    }

    /**
     * Getter for the submarine ship node.
     * 
     * @return The rectangle representing the submarine
     */
    public Rectangle getSubmarine(){
        return submarine;
    }

    /**
     * Setter for the grid representing the players ships.
     * 
     * @param ships The grid with each ships information included, representing the X,Y and orientation of each ship, with 1 = vertical
     */
    public void setPlayerShips(int[][] ships){
        playerShips = ships;
    }

    /**
     * Getter for the text currently in Label.
     * 
     * @return The text in Label.
     */
    public String getLabelText(){
        return label.getText();
    }

    /**
     * Getter for the label updated with the enemy move.
     * 
     * @return The text in the update label
     */
    public String getUpdateLabel(){
        return updateLabel.getText();
    }

    /**
     * Setter for the method run when the OK button is pressed.
     * 
     * @param method The method to be ran when the OK button is pressed
     */
    public void setUpdatePlayerShips(Runnable method){
        confirmButton.setOnAction(event -> method.run());
    }

    /**
     * Setter for the method run when the attack button is pressed. 
     * 
     * @param method The method to be ran when the attack button is pressed
     */
    public void setRound(Consumer<Integer> method){
        attackButton.setOnAction(event -> method.accept(round));
    }

    /**
     * Setter for the text in Label.
     * 
     * @param string The text to change the Label to show
     */
    public void setLabelText(String string){
        label.setText(string);
    }

    /**
     * Method that ends the game and announces the winner to the player.
     * 
     * @param winner The name of the winner, "Enemy" or "Player"
     */
    public void setWinner(String winner){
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
    public void changeErrorLabel(int error){

        switch(error){
            case 1:
                errorLabel.setText("The ship is out of bounds, re-place it within the water");
        
                // if there is an overlap when placing the second ship
                if(checkOverlap() && currentShip == submarine){
                    errorLabel.setText("A ship is already placed here, choose another place");
                } 
                break;
            case 2:
                errorLabel.setText("Click on the grid to place your ship");
                errorLabel.setLayoutX(150);
                break;

            default:
        }
        errorLabel.setVisible(true);
    }

    /**
     * Method to change currentShip being placed from the first ship, destroyer, to the second, submarine.
     */
    public void changeShip(){
        horizontalButton.setSelected(false);
        verticalButton.setSelected(true);
        verticalShip = true;
        currentShip.setOpacity(1);
        currentShip = submarine;
        line1.setVisible(true);
    }

    /**
     * Event listener for player clicking on the grid to place their ship.
     * 
     * @param event The player clicking on the grid
     */
    public void showShip(MouseEvent event){
        if(!label.getText().equals("All ships placed")){
            System.out.println("hi");
            setCurrentShip();
            showCurrentShip(event);
        }
    }

    /**
     * Method for finding where on the grid the player has clicked and showing the ship accordingly.
     * 
     * @param event The player clicking on the grid
     */
    public void showCurrentShip(MouseEvent event) {
        System.out.println(event.getSource() + "/" + event.getTarget() + "/" + event.getEventType() + "/" + event.getX() + "/" + event.getY() + "/" +  event.getScreenX() + "/" + event.getScreenY() + "/" + event.getButton() + "/" + event.getClickCount() + "/" + event.isShiftDown() + "/" + event.isControlDown() + "/" + event.isAltDown() + "/" + event.isMetaDown() + "/" + event.isPrimaryButtonDown() + "/" + event.isMiddleButtonDown() + "/" + event.isSecondaryButtonDown() + "/" + event.isBackButtonDown() + "/" + event.isBackButtonDown() + "/" + event.isForwardButtonDown() + "/" + event.isSynthesized() + "/" + event.isPopupTrigger() + "/" + event.isStillSincePress() + "/" + event.getPickResult());

        // intitialise boundaries for all parts of the grid
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                gridCells[i][j] = grid.getCellBounds(i, j);
                System.out.println(gridCells[i][j]);
            }
        }

        // hide error label and reset colour of ship to grey
        errorLabel.setVisible(false);
        currentShip.setFill(Paint.valueOf("969696"));
        
        System.out.println("x: " + event.getX() + "y: " + event.getY());
        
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
                            System.out.println("hi");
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
    public Boolean checkOverlap(){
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
     * Event listener for when the vertical button is toggled, rotates the ship to place vertically.
     * 
     * @param event Vertical button is toggled
     */
    public void vertical(ActionEvent event) {
        setCurrentShip();
        currentShip.setVisible(false);
        verticalShip = true;
        horizontalButton.setSelected(false);
        currentShip.setRotate(0);
    }

    /**
     * Event listener for when the horizontal button is toggled, rotates the ship to place horizontally.
     * 
     * @param event Horizontal button is toggled
     */
    public void horizontal(ActionEvent event) {
        setCurrentShip();
        currentShip.setVisible(false);
        verticalShip = false;
        verticalButton.setSelected(false);
        currentShip.setRotate(-90);
    }

    /**
     * Method to set the currentShip to what ship is being placed.
     */
    public void setCurrentShip(){
        if(label.getText().equals("Place ship 1")){
            currentShip = destroyer;
        } else {
            currentShip = submarine;
        }
    }

    /**
     * Method to hide all UI associated with the player placing ships during setup.
     */
    public void startGame(){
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
     * Event handler for when the user clicks on a space on the attack grid.
     * 
     * @param event A space on the grid is toggled
     */
    public void showCurrentPeg(ActionEvent event) {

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
     * Method to present the enemy move on the GUI to the user.
     * 
     * @param move The space on the grid the enemy has attacked
     */
    public void setEnemyMove(String move){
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
    public void setCurrentResult(PegType result){
        int X;
        int Y;
        currentMove.setMouseTransparent(true);
        currentMove.setDisable(true);

        switch(result){
            case HIT:
                Polygon currentPolygon = hitPegs.get(hitPeg);
                X = currentMove.getId().charAt(0) - 'A';
                Y = currentMove.getId().charAt(1) - '0';
                currentPolygon.setTranslateX((X-1)*83);
                currentPolygon.setTranslateY((Y-1)*83);
                currentPolygon.setVisible(true);
                hitPeg++;
                instructionLabel.setText("A hit!");
                break;
            default:
                Circle currentCircle = missPegs.get(missPeg);
                X = currentMove.getId().charAt(0) - 'A';
                Y = currentMove.getId().charAt(1) - '0';
                currentCircle.setTranslateX((X-1)*83);
                currentCircle.setTranslateY((Y-1)*83);
                currentCircle.setVisible(true);
                missPeg++;
                instructionLabel.setText("A miss!");
        }

        attackButton.setDisable(true);
        round++;
    }

    @Override
    public void start(Stage primaryStage){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("GUI.fxml"));
            Scene scene = new Scene(root, 1000, 567);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Battleships");
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
     * Code below is acredited to Dave Cohen (d.cohen@rhul.ac.uk) from the Royal Holloway course CS2800
     * 
     */

    private static volatile GUIView instance = null;

    /**
     * Method that runs when the view is launched.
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
  
    /**
     * **
     * This is a Singleton View constructed by the JavaaFX Thread and made available through this
     * method.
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
  
      return instance;
    }

}
