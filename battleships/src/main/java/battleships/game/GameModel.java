package battleships.game;

public class GameModel {
    private int size;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";
    private PegGrid enemyPegGrid;
    private PegGrid playerPegGrid;
    private ShipGrid enemyShipGrid;
    private ShipGrid playerShipGrid;

    public GameModel() throws InvalidGridSizeException{
        enemyPegGrid = new PegGrid(10);
        playerPegGrid = new PegGrid(10);
        enemyShipGrid = new ShipGrid(10);
        playerShipGrid = new ShipGrid(10);
        size = 10;

    }

    public GameModel(int size) throws InvalidGridSizeException{
        enemyPegGrid = new PegGrid(size);
        playerPegGrid = new PegGrid(size);
        enemyShipGrid = new ShipGrid(size);
        playerShipGrid = new ShipGrid(size);  
        this.size = size;      
    }

    public int getSize(){
        return size;
    }

    public PegGrid getEnemyPegGrid() {
        return enemyPegGrid;
    }

    public PegGrid getPlayerPegGrid() {
        return playerPegGrid;
    }

    public ShipGrid getEnemyShipGrid() {
        return enemyShipGrid;
    }

    public ShipGrid getPlayerShipGrid() {
        return playerShipGrid;
    }

    public void updateEnemyShipGrid(Ship enemyShip) throws InvalidShipPlacementException, InvalidGridSpaceException {
        enemyShipGrid.placeShip(enemyShip);
    }

    public void updatePlayerShipGrid(Ship playerShip) throws InvalidShipPlacementException, InvalidGridSpaceException {
        playerShipGrid.placeShip(playerShip);
    }

    public boolean updateEnemyPegGrid(String gridSpace) throws InvalidGridSpaceException {
       PegType move =  playerShipGrid.checkHit(gridSpace);
       enemyPegGrid.addPeg(move, gridSpace);
        return switch (move) {
            case HIT -> true;
            default -> false;
        };
    }

    public boolean updatePlayerPegGrid(String gridSpace) throws InvalidGridSpaceException {
        PegType move =  enemyShipGrid.checkHit(gridSpace);
        playerPegGrid.addPeg(move, gridSpace);
         return switch (move) {
             case HIT -> true;
             default -> false;
         };
    }

    public String checkWinner() {
        if(playerShipGrid.getShipsSunk() == playerShipGrid.getShipNumber()){
            return "Enemy";
        } else if (enemyShipGrid.getShipsSunk() == enemyShipGrid.getShipNumber()){
            return "Player";
        }
        return "None";
    }
}
