import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import concurrencyPrototypes.ConcurrentPrototype;
import concurrencyPrototypes.ConcurrentPrototypeWithInput;

public class TestConcurrentPrototypes {
    private int amount = 0;
    private final PrintStream printOut = System.out;
    private final ByteArrayOutputStream streamCaptor = new ByteArrayOutputStream();

    //https://www.baeldung.com/java-junit-testing-system-in
    void provideInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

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
     * Test1: Test for correctness of concurrent prototype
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

    /*
     * Test2: Test for correctness of concurrent prototype with input
     */
    @Test
    void testOutput2(){
        provideInput("1\n2\n3");

        ConcurrentPrototypeWithInput obj = new ConcurrentPrototypeWithInput();
        // start new threads running on this object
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
                     thread: 0 output: 1\r
                     thread: 1 output: 2\r
                     thread: 2 output: 3 """ //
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
