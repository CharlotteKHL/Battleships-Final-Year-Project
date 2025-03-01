package battleships.game;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Bounds;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
     * Event listener for the OK button, places ship if in a valid place, otherwise tells the user an appropriate error message.
     * 
     * @param event OK button pressed
     */
    public void placeShip(ActionEvent event) {
        setCurrentShip();

        // if the current placement is invalid
        if(currentShip.getFill().equals(Paint.valueOf("df8b8b"))){
            errorLabel.setLayoutX(100);
            errorLabel.setText("The ship is out of bounds, re-place it within the water");

            // if there is an overlap when placing the second ship
            if(checkOverlap() && currentShip == submarine){
                errorLabel.setText("A ship is already placed here, choose another place");
            } 
            errorLabel.setVisible(true);

        // if the user has not chosen a place on the grid but has pressed OK
        } else if ((playerShips[0][0] == 4 && currentShip == destroyer) || (playerShips[1][0] == 4 && currentShip == submarine)) {
            errorLabel.setText("Click on the grid to place your ship");
            errorLabel.setLayoutX(150);
            errorLabel.setVisible(true);

        // if the placement of the first ship is valid
        } else if (currentShip == destroyer) {
            label.setText("Place ship 2");
            horizontalButton.setSelected(false);
            verticalButton.setSelected(true);
            verticalShip = true;
            currentShip.setOpacity(1);
            currentShip = submarine;

        // if the placement of the second ship is valid
        } else {
            label.setText("All ships placed");
        }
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
    
    /**
     * Method to launch the GUI to the user.
     */
    public void setup() {
    	launch();
    }
}
