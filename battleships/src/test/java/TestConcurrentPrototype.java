import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import concurrencyPrototypes.ConcurrentPrototype;

public class TestConcurrentPrototype {
    private int amount = 0;
    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();

    /*
     * Setup System.out.println captor
     */
    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(streamCaptor));
    }

    /*
     * Setup reset of System.out.println captor
     */
    @AfterEach
    public void tearDown() {
        System.setOut(printOut);
    }

    /*
     * Test: Test for correctness of concurrent prototype
     */
    @Test
    void testOutput(){
        ConcurrentPrototype obj = new ConcurrentPrototype();
        Thread thread = new Thread(obj);
        Thread thread2 = new Thread(obj);
        Thread thread3 = new Thread(obj);
        System.out.println("Threads start");
        thread.start();
        thread2.start();
        thread3.start();

        while(thread.isAlive() || thread2.isAlive() || thread3.isAlive()){}

        assertEquals("""
                     Threads start\r
                     thread: 1\r
                     thread: 2\r
                     thread: 3""" //
        //
        //
        , streamCaptor.toString().trim());
    }


    public void run() {
        print();
    }

    public synchronized void print(){
        System.out.println("thread: " + amount);
        amount++;
    }
}
