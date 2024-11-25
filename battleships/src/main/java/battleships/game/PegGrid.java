package battleships.game;

/**
 * Class to represent the grid pegs are placed on
 */
public class PegGrid {
    int size;

    public PegGrid(){}

    public PegGrid(int size){
        this.size = size;
    }

    public int getSize() {
        return size;
    }

}
