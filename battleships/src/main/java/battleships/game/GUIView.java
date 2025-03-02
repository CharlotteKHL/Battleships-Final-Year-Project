package battleships.game;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * A GUI View class used to interact with the user.
 */
public class GUIView extends Application {

    private Bounds[][] gridCells = new Bounds[3][3];
    private Boolean verticalShip = true;
    private Rectangle currentShip;
    private int playerShips[][] = {{4,4,1}, {4,4,1}};
    @FXML
    private GridPane grid;

    @FXML
    private Button confirmButton;

    @FXML
    private Rectangle destroyer;

    @FXML
    private Rectangle submarine;

    @FXML
    private Label label;

    @FXML
    private Label errorLabel;

    @FXML
    private ToggleButton horizontalButton;

    @FXML
    private ToggleButton verticalButton;

    /**
     * Getter for the player ships placement.
     * 
     * @return The integer grid, with the each row representing the X,Y and orientation of each ship, with 1 = vertical
     */
    public int[][] getPlayerShips(){
        return playerShips;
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
     * Setter for the method run when the OK button is pressed.
     * 
     * @param method The method to be ran when the OK button is pressed
     */
    public void setUpdatePlayerShips(Runnable method){
        confirmButton.setOnAction(event -> method.run());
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
     * Method to change the error label to the appropriate message and center the label.
     * 
     * @param error The error to display; 1 = out of bounds, 2 = overlapping ships, 3 = ship placement not chosen
     */
    public void changeErrorLabel(int error){

        switch(error){
            case 1:
                errorLabel.setLayoutX(100);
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
    }

    /**
     * Event listener for player clicking on the grid to place their ship.
     * 
     * @param event The player clicking on the grid
     */
    public void showShip(MouseEvent event){
        if(!label.getText().equals("All ships placed")){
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
    }

    @Override
    public void start(Stage primaryStage){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("GUI.fxml"));
            Scene scene = new Scene(root, 486, 567);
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
