package battleships.game;

/**
 * Exception thrown when attempting to create an invalid grid size (smaller than 3 and larger than 10).
 */
public class InvalidGridSizeException extends Exception {

    /**
     * Constructor for an InvalidGridSizeException.
     * 
     * @param messageIs Is the message to display when exception is thrown
     */
    public InvalidGridSizeException(String message){
        super(message);
        
    }
}
