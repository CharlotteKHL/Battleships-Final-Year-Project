package battleships.game;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to represent the Grid that Ships are placed on.
 */
public class ShipGrid {

    private int size;
    private int shipsSunk = 0;
    private int[][] grid;
    private List<Ship> ships = new ArrayList<>();
    private final String OFFGRIDEXCEPTION = "This grid space is off the grid";
    private final String INVALIDCHAREXCEPTION = "This grid space includes invalid characters";
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";
    private final String INVALIDSHIPSTARTEXCEPTION = "The head of this ship is placed off the grid";
    private final String SHIPOFFGRIDEXCEPTION = "Ship cannot be placed here, the tail end is off the grid";
    private final String OCCUPIEDSPACEEXCEPTION = "Ship cannot be placed here, there is another ship in this grid space";
    private final String INVALIDLENGTHGRIDSPACEEXCEPTION = "This grid space is not the right length, keep it to 2 characters long, e.g. A1";

    /**
     * Constructor for ShipGrids, initialising a grid of size 10x10.
     */
    public ShipGrid() {

        this.size = 10; // number of rows/columns

        grid = new int[size][size];

        // initialise grid
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = 0; //0 means no ship occupies this grid space
            }
        }
    }

    /**
     * Constructor for ShipGrids, specifying a size up to 10x10.
     *
     * @param size The number of columns/rows in the grid
     * @throws InvalidGridSizeException The exception thrown if size provided is
     * less than 3 or more than 10
     */
    public ShipGrid(int size) throws InvalidGridSizeException {

        /* grid size of 2 and lower is too small to place multiple ships
        and grid size of more than 10 is too big for the number of ships in the real game (real board game is a 10x10 grid) */
        if (size < 3 || size > 10) {
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }

        this.size = size; // number of rows/columns

        // initialise grid
        grid = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = 0; //0 means no ship occupies this grid space
            }
        }

    }

    /**
     * Method to add a ship to the grid, depending on where the start of the
     * ship is and its orientation.
     *
     * @param ship The ship to be added to the grid
     */
    public void placeShip(Ship ship) throws InvalidShipPlacementException, InvalidGridSpaceException {
        String start = ship.getStart();

        if (start.length() > 2 || start.length() < 2) {
            throw new InvalidGridSpaceException(INVALIDLENGTHGRIDSPACEEXCEPTION);
        }

        int column = start.charAt(0) - 'A';
        int row = start.charAt(1) - '0';

        if (column < 0 || column > size - 1 || row < 0 || row > size - 1) {
            if (start.charAt(0) >= 'A' && start.charAt(0) <= 'Z' && start.charAt(1) >= '1' && start.charAt(1) <= '9') {
                throw new InvalidShipPlacementException(INVALIDSHIPSTARTEXCEPTION);
            } else {
                throw new InvalidGridSpaceException(INVALIDCHAREXCEPTION);
            }
        }

        ships.add(ship); // if ship starts in a valid space, add it to the list

        if (ship.getOrientation() == Orientation.HORIZONTAL) {

            for (int i = column; i < column + ship.getLength(); i++) {
                if (i >= size) { // if the ship is off the grid during placement, remove it from list, reset grid and throw exception
                    ships.remove(ship);
                    throw new InvalidShipPlacementException(SHIPOFFGRIDEXCEPTION);
                } else if (grid[row][i] != 0) {
                    for (int j = i; j >= column; j--) {
                        grid[row][j] = 0;
                    }
                    ships.remove(ship);
                    throw new InvalidShipPlacementException(OCCUPIEDSPACEEXCEPTION);
                }
                grid[row][i] = ships.size(); 
                /* The ship is represented on the grid by the number it is in the list 
                (e.g. if the first ship added, all 1s on grid is that ship) */
            }

        } else {

            for (int i = row; i < row + ship.getLength(); i++) {
                if (i >= size) { // if the ship is off the grid during placement, remove it from list, reset grid and throw exception
                    ships.remove(ship);
                    throw new InvalidShipPlacementException(SHIPOFFGRIDEXCEPTION);
                } else if (grid[i][column] != 0) {
                    for (int j = i; j >= row; j--) {
                        grid[j][column] = 0;
                    }
                    ships.remove(ship);
                    throw new InvalidShipPlacementException(OCCUPIEDSPACEEXCEPTION);
                }
                grid[i][column] = ships.size();
                /* The ship is represented on the grid by the number it is in the list 
                (e.g. if the first ship added, all 1s on grid is that ship) */
            }
        }

    }

    /**
     * Method to check if a given grid space results in a hit or miss, if
     * hitting a ship updates the ship and grid to reflect.
     *
     * @param gridSpace The grid space to check for a ship
     * @return A peg representing hit or miss
     * @throws InvalidGridSpaceException Exception thrown when grid space given
     * to be checked is off the current grid or invalid
     */
    public PegType checkHit(String gridSpace) throws InvalidGridSpaceException {

        // validate gridspace is on the board, if not throw an exception:

        if (gridSpace.length() > 2 || gridSpace.length() < 2) {
            throw new InvalidGridSpaceException(INVALIDLENGTHGRIDSPACEEXCEPTION);
        }

        int column = gridSpace.charAt(0) - 'A';
        int row = gridSpace.charAt(1) - '0';

        if (column < 0 || column > size - 1 || row < 0 || row > size - 1) {

            if (gridSpace.charAt(0) >= 'A' && gridSpace.charAt(0) <= 'Z' && gridSpace.charAt(1) >= '1' && gridSpace.charAt(1) <= '9') {
                throw new InvalidGridSpaceException(OFFGRIDEXCEPTION);
            } else {
                throw new InvalidGridSpaceException(INVALIDCHAREXCEPTION);
            }

        }

        switch (grid[row][column]) {
            case 0 -> { // 0 by default
                return PegType.MISS;
            }
            default -> { 
                /* The ship is represented on the grid by the number it is in the list 
                (e.g. if the first ship added, all 1s on grid is that ship) */
                Ship ship = ships.get(grid[row][column] - 1);
                grid[row][column] = grid[row][column] * -1; // if a part is hit, sets that part of the ship on the grid to be the same int but negative
                ship.updateDestroyed();
                if (ship.getDestroyed()) {
                    shipsSunk++;
                }
                return PegType.HIT;
            }
        }
    }

    /**
     * Getter for number of ships placed on the grid.
     *
     * @return The number of ships currently on the grid
     */
    public int getShipNumber() {
        return ships.size();
    }

    /**
     * Getter for the size of the grid.
     *
     * @return The size of the grid, number of rows/columns
     */
    public int getSize() {
        return size;
    }

    /**
     * Getter for the number of ships sunk on the grid.
     *
     * @return the number of ships sunk on the grid
     */
    public int getShipsSunk() {
        return shipsSunk;
    }

    /**
     * Getter for the list of ships currently on the grid, including those
     * destroyed.
     *
     * @return The number of ships currently on the grid
     */
    public List<Ship> getShips() {
        return ships;
    }

    /**
     * Getter for the 2D int grid representing the ShipGrid.
     *
     * @return The grid, where 0 is no ship and any other number is the number
     * of the ship in the ships list +1
     */
    public int[][] getGrid() {
        return grid;
    }
}
