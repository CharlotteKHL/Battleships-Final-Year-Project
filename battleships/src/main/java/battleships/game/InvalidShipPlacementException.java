package battleships.game;

/**
 * Exception thrown when it is attempted to place a ship where another ship exists on the grid.
 */
public class InvalidShipPlacementException extends Exception {

    /**
     * Constructor for an InvalidShipPlacementException.
     * 
     * @param message Is the message to display when exception is thrown
     */
    public InvalidShipPlacementException(String message){
        super(message);
        
    }

}
