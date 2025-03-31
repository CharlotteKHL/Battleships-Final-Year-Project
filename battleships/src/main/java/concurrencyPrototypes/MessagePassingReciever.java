package concurrencyPrototypes;

/**
 * Class that acts as a recieving game when message passing between threads.
 */
public class MessagePassingReciever implements Runnable{

    private MessagePassingSender sender;
    private int movesRecieved = 0;

    /**
     * Constructor for reciever game class.
     * 
     * @param sender The thread the the reciever is receieving messages
     */
    public MessagePassingReciever(MessagePassingSender sender){
        this.sender = sender;
    }
    
    /**
     * Method run by the reciever thread when start() is invoked.
     */
    @Override
    public void run() {

        while(movesRecieved < 9){
            try {
                System.out.println("Move recieved: " + sender.getGameMove());
                movesRecieved++;
            } catch (InterruptedException ex) {
            }
        }

    }
}
