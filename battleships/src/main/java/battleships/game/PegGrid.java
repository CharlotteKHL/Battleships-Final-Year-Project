package battleships.game;

/**
 * Class to represent the grid pegs are placed on
 */
public class PegGrid {
    private int size;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";

    public PegGrid(){
        size = 10;
    }

    public PegGrid(int size) throws InvalidGridSizeException {
        if(size < 3 || size > 10){
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }
        this.size = size;
    }

    public int getSize() {
        return size;
    }

}
