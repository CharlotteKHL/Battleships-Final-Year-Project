package concurrencyPrototypes;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Class that acts as a sending game when message passing between threads.
 */
public class MessagePassingSender implements Runnable {

    private Queue<String> movesRecieved = new LinkedList<>();
    private String[] moves = {"A0", "A1", "A2", "B0", "B1", "B2", "C0", "C1", "C2"};
    private final int MAX = 2;

    /**
     * Method to add a move to the queue and notify the waiting reciever thread, with a MAX of 2 moves added at a time.
     * 
     * @param move The recent move made by the player
     */
    public synchronized void newGameMove(String move) throws InterruptedException {
        while(movesRecieved.size() == MAX){
            wait();
        }
        movesRecieved.add(move);
        notify();
    }

    /**
     * Method used by the reciever thread to retrieve the new move from the queue, the reciever thread is made to wait if there are no new moves.
     * 
     * @return The move at the front of the queue
     * @throws InterruptedException If the thread is interrupted when waiting
     */
    public synchronized String getGameMove() throws InterruptedException {
        notify();
        while(movesRecieved.size() == 0){
            wait();
        }
        return movesRecieved.remove();
    }

    /**
     * Method run by the sender thread when start() is invoked.
     */
    @Override
    public void run() {

        for(int i = 0; i < moves.length; i++){
            try {
                newGameMove(moves[i]);
            } catch (InterruptedException ex) {
            }
        }

    }

}
