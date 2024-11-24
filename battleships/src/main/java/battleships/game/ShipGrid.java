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
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 2 and 10";

    /**
     * Constructor for ShipGrids.
     */
    public ShipGrid() {

        this.size = 10;

        grid = new int[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                grid[i][j] = 0;
            }
        }
    }

    public ShipGrid(int size) throws InvalidGridSizeException {

        if(size < 3 || size > 10){
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }

        this.size = size;
        grid = new int[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                grid[i][j] = 0;
            }
        }

    }

    public void placeShip(Ship ship){
        String start = ship.getStart();
        int column = start.charAt(0) - 'A';
        int row = start.charAt(1) - '0';
        ships.add(ship);

        if(ship.getOrientation() == Orientation.HORIZONTAL){

            for(int i = column; i < column+ship.getLength(); i++){
                grid[row][i] = ships.size();
            }

        } else {

            for(int i = row; i < row+ship.getLength(); i++){
                grid[i][column] = ships.size();
            }
        }
    }

    public PegType checkHit(String gridSpace)  throws InvalidGridSpaceException {
        int column = gridSpace.charAt(0) - 'A';
        int row = gridSpace.charAt(1) - '0';

        if(column < 0 || column > size-1 || row < 0 || row > size-1){

            if(gridSpace.charAt(0) >= 'A' && gridSpace.charAt(0) <= 'J' && gridSpace.charAt(1) >= '1' && gridSpace.charAt(1) <= '9'){
                throw new InvalidGridSpaceException(OFFGRIDEXCEPTION);
            } else  {
                throw new InvalidGridSpaceException(INVALIDCHAREXCEPTION);
            }
            
        }

        switch (grid[row][column]) {
            case 0 -> {
                return PegType.MISS;
            }
            default -> {
                Ship ship = ships.get(grid[row][column] - 1);
                ship.updateDestroyed();
                if(ship.getDestroyed()){
                    shipsSunk++;
                }
                return PegType.HIT;
            }
        }
    }

    public int getShipNumber(){
        return ships.size();
    }

    public int getSize(){
        return size;
    }

    public int getShipsSunk(){
        return shipsSunk;
    }

    public List<Ship> getShips() {
        return ships;
    }
}
