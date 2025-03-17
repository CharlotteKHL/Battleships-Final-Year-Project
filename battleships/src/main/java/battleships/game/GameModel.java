package battleships.game;

/**
 * Model class for the game, initialising, holding and handling game data.
 */
public class GameModel {

    private int size;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";
    private PegGrid enemyPegGrid;
    private PegGrid playerPegGrid;
    private ShipGrid enemyShipGrid;
    private ShipGrid playerShipGrid;

    /**
     * Default constructor for GameModel class, initialising a ShipGrid and
     * PegGrid for each player with a size of 10x10.
     *
     * @throws InvalidGridSizeException Thrown if a size below 3 or more than 10
     * is used to initialise the grids
     */
    public GameModel() throws InvalidGridSizeException {
        enemyPegGrid = new PegGrid(10);
        playerPegGrid = new PegGrid(10);
        enemyShipGrid = new ShipGrid(10);
        playerShipGrid = new ShipGrid(10);
        size = 10;

    }

    /**
     * Constructor for GameModel class, initialising a ShipGrid and PegGrid for
     * each player with a specified size.
     *
     * @param size The specified number of columns/rows of the grids to
     * initialise
     * @throws InvalidGridSizeException Thrown if size inputed is below 3 or
     * more than 10
     */
    public GameModel(int size) throws InvalidGridSizeException {
        enemyPegGrid = new PegGrid(size);
        playerPegGrid = new PegGrid(size);
        enemyShipGrid = new ShipGrid(size);
        playerShipGrid = new ShipGrid(size);
        this.size = size;
    }

    /**
     * Getter for the size of the grid (number of columns/rows).
     *
     * @return The number of columns/rows in the grid
     */
    public int getSize() {
        return size;
    }

    /**
     * Getter for the enemys PegGrid.
     *
     * @return The enemy PegGrid
     */
    public PegGrid getEnemyPegGrid() {
        return enemyPegGrid;
    }

    /**
     * Getter for the players PegGrid.
     *
     * @return The players PegGrid
     */
    public PegGrid getPlayerPegGrid() {
        return playerPegGrid;
    }

    /**
     * Getter for the enemys ShipGrid.
     *
     * @return The enemy ShipGrid
     */
    public ShipGrid getEnemyShipGrid() {
        return enemyShipGrid;
    }

    /**
     * Getter for the players ShipGrid.
     *
     * @return The players ShipGrid
     */
    public ShipGrid getPlayerShipGrid() {
        return playerShipGrid;
    }

    /**
     * Method to place a ship on the enemy ShipGrid.
     *
     * @param enemyShip The ship to add to the enemy ShipGrid
     * @throws InvalidShipPlacementException Thrown if the ship placement is
     * invalid, i.e. off the grid or starting/ending off the grid
     * @throws InvalidGridSpaceException Thrown if the start of the ship is on
     * an invalid grid space
     */
    public void updateEnemyShipGrid(Ship enemyShip) throws InvalidShipPlacementException, InvalidGridSpaceException {
        enemyShipGrid.placeShip(enemyShip);
    }

    /**
     * Method to place a ship on the players ShipGrid.
     *
     * @param playerShip The ship to add to the players ShipGrid
     * @throws InvalidShipPlacementException Thrown if the ship placement is
     * invalid, i.e. off the grid or starting/ending off the grid
     * @throws InvalidGridSpaceException Thrown if the start of the ship is on
     * an invalid grid space
     */
    public void updatePlayerShipGrid(Ship playerShip) throws InvalidShipPlacementException, InvalidGridSpaceException {
        playerShipGrid.placeShip(playerShip);
    }

    /**
     * Method to update the enemy PegGrid, depending on if the chosen grid space
     * hits a ship on the players ShipGrid.
     *
     * @param gridSpace The grid space to be checked on the players ShipGrid for
     * a hit, and the space on the enemys PegGrid to be updated
     * @return True if HIT, False if MISS
     * @throws InvalidGridSpaceException Thrown if string is an invalid
     * gridspace, i.e. off the grid, too long or including invalid chararacters
     */
    public boolean updateEnemyPegGrid(String gridSpace) throws InvalidGridSpaceException {
        PegType move = playerShipGrid.checkHit(gridSpace);
        enemyPegGrid.addPeg(move, gridSpace);
        return switch (move) { // returns true if the enemy move has resulted in a hit
            case HIT ->
                true;
            default ->
                false;
        };
    }

    /**
     * Method to update the players PegGrid, depending on if the chosen grid
     * space hits a ship on the enemy ShipGrid.
     *
     * @param gridSpace The grid space to be checked on the enemy ShipGrid for a
     * hit, and the space on the players PegGrid to be updated
     * @return True if HIT, False if MISS
     * @throws InvalidGridSpaceException Thrown if string is an invalid
     * gridspace, i.e. off the grid, too long or including invalid chararacters
     */
    public boolean updatePlayerPegGrid(String gridSpace) throws InvalidGridSpaceException {
        PegType move = enemyShipGrid.checkHit(gridSpace);
        playerPegGrid.addPeg(move, gridSpace);
        return switch (move) { // return true if the player move has resulted in a hit
            case HIT ->
                true;
            default ->
                false;
        };
    }

    /**
     * Method to check both ShipGrids for a winner, the win condition: number of
     * ships sunk = number of ships on grid.
     *
     * @return "Player" if player has won, "Enemy" if enemy has won and "None"
     * if no current winner
     */
    public String checkWinner() {
        if (playerShipGrid.getShipsSunk() == playerShipGrid.getShipNumber()) {
            return "Enemy";
        } else if (enemyShipGrid.getShipsSunk() == enemyShipGrid.getShipNumber()) {
            return "Player";
        }
        return "None";
    }

}
