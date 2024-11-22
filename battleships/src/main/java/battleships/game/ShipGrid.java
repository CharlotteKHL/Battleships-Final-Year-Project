package battleships.game;

/**
 * Class to represent the Grid that Ships are placed on.
 */
public class ShipGrid {
    private int size;
    private int shipNumber = 0;

    /**
     * Constructor for ShipGrids.
     */
    public ShipGrid() {}

    public ShipGrid(int size){
        this.size = size*size;
    }

    public void placeShip(Ship ship){
        shipNumber++;
    }

    public int getShipNumber(){
        return shipNumber;
    }

    public int getSize(){
        return size;
    }
}
