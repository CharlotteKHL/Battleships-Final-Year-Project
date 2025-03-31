import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import battleships.game.InvalidGridSizeException;
import concurrencyPrototypes.MessagePassingReciever;
import concurrencyPrototypes.MessagePassingSender;

public class TestMessagePassingPrototype {

    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() throws InvalidGridSizeException {
        System.setOut(new PrintStream(streamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(printOut);
    }

    @Test
    /*
     * Test1: Test messages can be sent between two game threads
     */
    void testMessagePassing() throws InterruptedException {
        MessagePassingSender sender = new MessagePassingSender();
        Thread senderThread = new Thread(sender);
        senderThread.start();
        MessagePassingReciever reciever = new MessagePassingReciever(sender);
        Thread recieverThread = new Thread(reciever);
        recieverThread.start();

        while(recieverThread.isAlive()){}

        assertEquals(
            "Move recieved: A0\r\n" + //
            "Move recieved: A1\r\n" + //
            "Move recieved: A2\r\n" + //
            "Move recieved: B0\r\n" + //
            "Move recieved: B1\r\n" + //
            "Move recieved: B2\r\n" + //
            "Move recieved: C0\r\n" + //
            "Move recieved: C1\r\n" + //
            "Move recieved: C2", streamCaptor.toString().trim());
            
    }


}
