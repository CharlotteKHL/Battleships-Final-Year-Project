package battleships.game;

/**
 * Exception thrown when trying to interact with a space off the game grid.
 */
public class InvalidGridSpaceException extends Exception {

    /**
     * Constructor for an InvalidGridSpaceException.
     *
     * @param message Is the message to display when exception is thrown
     */
    public InvalidGridSpaceException(String message) {
        super(message);
    }

}
