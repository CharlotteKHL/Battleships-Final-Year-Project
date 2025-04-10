package concurrencyPrototypes;

import java.util.Scanner;

/**
 * Class to display the use of threads and concurrency when user input is involved.
 */
public class ConcurrentPrototypeWithInput implements Runnable {
  public static int amount = 0;
  public static int input = 0;
  public Scanner scanner = new Scanner(System.in);

  /**
   * Main.
   */
  public static void main(String[] args) {
    ConcurrentPrototypeWithInput obj = new ConcurrentPrototypeWithInput();
    // start new threads running on this object
    System.out.println("Threads start");
    Thread thread = new Thread(obj);
    Thread thread2 = new Thread(obj);
    Thread thread3 = new Thread(obj);
    thread.start();
    thread2.start();
    thread3.start();
  }

  // the code that the threads run
  @Override
  public void run() {
    scan();
    print();
  }

  /*
   * thread-safe methods, synchronized meaning no other thread can access it while one thread is
   * running it: Scan and print are separate, so one thread can print while the other asks for
   * input, does not need to wait
   */

  /**
   * Method used to acquire input from the user using Scanner object.
   */
  public synchronized void scan() {
    input = scanner.nextInt();
  }
  
  /**
   * Method used to print out the thread number, kept by amount, 
   * and the input of the user for that specified thread.
   */
  public synchronized void print() {
    System.out.println("thread: " + amount + " output: " + input);
    amount++;
  }

}
