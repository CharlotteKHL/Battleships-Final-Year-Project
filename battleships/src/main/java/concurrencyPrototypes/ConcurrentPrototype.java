package concurrencyPrototypes;

/**
 * Class to display concurrency using variable sharing and threads.
 */
public class ConcurrentPrototype implements Runnable {
  public static int amount = 0;

  /**
   * Main.
   */
  public static void main(String[] args) {
    ConcurrentPrototype obj = new ConcurrentPrototype();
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
    print();
  }

  /* thread-safe code, synchronized meaning no other thread can access it 
   * while one thread is running it
   */
  
  /**
   * Simple method to count number of threads and print out current total number.
   */
  public synchronized void print() {
    amount++;
    System.out.println("thread: " + amount);
  }

}
