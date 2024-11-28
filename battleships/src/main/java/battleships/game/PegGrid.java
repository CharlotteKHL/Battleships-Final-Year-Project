package battleships.game;

/**
 * Class to represent the grid pegs are placed on
 */
public class PegGrid {
    private int size;
    private PegType[][] grid;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";
    private final String OFFGRIDEXCEPTION = "This grid space is off the grid";
    private final String INVALIDCHAREXCEPTION = "This grid space includes invalid characters";
    private final String LONGGRIDSPACEEXCEPTION = "This grid space is too long, keep it to 2 characters long, e.g. A1";

    public PegGrid(){
        size = 10;
        grid = new PegType[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                grid[i][j] = PegType.NONE;
            }
        }
    }

    public PegGrid(int size) throws InvalidGridSizeException {
        if(size < 3 || size > 10){
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }
        this.size = size;

        grid = new PegType[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                grid[i][j] = PegType.NONE;
            }
        }
    }

    public int getSize() {
        return size;
    }

    public PegType checkPeg(String gridSpace) throws InvalidGridSpaceException {
        checkSpace(gridSpace);

        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';
        
        return grid[row][column];
    }

    public void addPeg(PegType peg, String gridSpace) throws InvalidGridSpaceException {
        checkSpace(gridSpace);
        
        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';

        grid[row][column] = peg;
    }

    private void checkSpace(String gridSpace) throws InvalidGridSpaceException{
        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';

        if (gridSpace.length() > 2){
            throw new InvalidGridSpaceException(LONGGRIDSPACEEXCEPTION);
        }

        if (column < 0 || column > size - 1 || row < 0 || row > size - 1) {

            if (gridSpace.charAt(0) >= 'A' && gridSpace.charAt(0) <= 'Z' && gridSpace.charAt(1) >= '1' && gridSpace.charAt(1) <= '9') {
                throw new InvalidGridSpaceException(OFFGRIDEXCEPTION);
            } else {
                throw new InvalidGridSpaceException(INVALIDCHAREXCEPTION);
            }

        }
    }

    public PegType[][] getGrid() {
        return grid;
    }

}
