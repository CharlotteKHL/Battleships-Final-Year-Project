package battleships.game;

/**
 * Exception thrown when user inputs a space to attack which they already have
 * attacked.
 */
public class IllegalMoveException extends Exception {

    /**
     * Constructor for an IllegalMoveException.
     *
     * @param message Is the message to display when exception is thrown
     */
    public IllegalMoveException(String message) {
        super(message);
    }
}
