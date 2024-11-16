package battleships;

/**
 * Class to represent the Grid that Ships are placed on.
 */
public class ShipGrid {
    private int size;

    /**
     * Constructor for ShipGrids.
     */
    public ShipGrid() {}

    public ShipGrid(int size){
        this.size = size*size;
    }

    public int getSize(){
        return size;
    }
}
