package battleships.game;

/**
 * Class to represent the grid pegs are placed on
 */
public class PegGrid {

    private int size;
    private int pegs;
    private PegType[][] grid;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";
    private final String OFFGRIDEXCEPTION = "This grid space is off the grid";
    private final String INVALIDCHAREXCEPTION = "This grid space includes invalid characters";
    private final String INVALIDLENGTHGRIDSPACEEXCEPTION = "This grid space is not the right length, keep it to 2 characters long, e.g. A1";

    /**
     * Default constructor for PegGrid class, creates a grid of size 10x10.
     */
    public PegGrid() {
        size = 10;
        grid = new PegType[size][size];

        // initialise peg grid
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = PegType.NONE;
            }
        }
    }

    /**
     * Constructor for PegGrid class with customisable size square grid.
     *
     * @param size The number of columns/rows in the square grid
     * @throws InvalidGridSizeException Thrown if parameter size is smaller than
     * 3 or larger than 10
     */
    public PegGrid(int size) throws InvalidGridSizeException {
        if (size < 3 || size > 10) {
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }
        this.size = size;

        // initialise peg grid
        grid = new PegType[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = PegType.NONE;
            }
        }
    }

    public int getPegNumber(){
        return pegs;
    }

    /**
     * Getter for the size of the PegGrid.
     *
     * @return The size of the grid (number of columns/rows)
     */
    public int getSize() {
        return size;
    }

    /**
     * Method to check the current peg on a specified grid space.
     *
     * @param gridSpace The grid space being checked
     * @return The PegType at the grid space being checked
     * @throws InvalidGridSpaceException Thrown if the grid space is invalid,
     * i.e. out of the grid, too long or including invalid characters
     */
    public PegType checkPeg(String gridSpace) throws InvalidGridSpaceException {
        checkSpace(gridSpace);

        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';

        return grid[row][column];
    }

    /**
     * Method to add a specified peg type at a specified grid space.
     *
     * @param peg The PegType to be added
     * @param gridSpace The grid space to overwrite
     * @throws InvalidGridSpaceException Thrown if the grid space is invalid,
     * i.e. out of the grid, too long or including invalid characters
     */
    public void addPeg(PegType peg, String gridSpace) throws InvalidGridSpaceException {
        checkSpace(gridSpace);

        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';
        pegs++;

        grid[row][column] = peg;
    }

    /**
     * Method to check if a string is a valid grid space for this grid.
     *
     * @param gridSpace The string of characters to be checked
     * @throws InvalidGridSpaceException Thrown if the string is invalid, i.e.
     * out of the grid, too long or including invalid characters
     */
    private void checkSpace(String gridSpace) throws InvalidGridSpaceException {
        
        if (gridSpace.length() > 2 || gridSpace.length() < 2) {
            throw new InvalidGridSpaceException(INVALIDLENGTHGRIDSPACEEXCEPTION);
        }

        int row = gridSpace.charAt(1) - '0';
        int column = gridSpace.charAt(0) - 'A';

        if (column < 0 || column > size - 1 || row < 0 || row > size - 1) {

            if (gridSpace.charAt(0) >= 'A' && gridSpace.charAt(0) <= 'Z' && gridSpace.charAt(1) >= '1' && gridSpace.charAt(1) <= '9') {
                throw new InvalidGridSpaceException(OFFGRIDEXCEPTION);
            } else {
                throw new InvalidGridSpaceException(INVALIDCHAREXCEPTION);
            }

        }
    }

    /**
     * Getter for the grid.
     *
     * @return The 2D grid of PegTypes
     */
    public PegType[][] getGrid() {
        return grid;
    }

}
