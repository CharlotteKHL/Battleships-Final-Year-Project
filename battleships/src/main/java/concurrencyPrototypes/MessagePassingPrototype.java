package concurrencyPrototypes;

/**
 * Class to showcase an implementation of message passing between threads that act as 2 games.
 */
public class MessagePassingPrototype {

    /**
     * Main.
     */
    public static void main(String[] args) {
        MessagePassingSender sender = new MessagePassingSender();
        Thread senderThread = new Thread(sender);
        senderThread.start();
        MessagePassingReciever reciever = new MessagePassingReciever(sender);
        Thread recieverThread = new Thread(reciever);
        recieverThread.start();
        
    }

}
