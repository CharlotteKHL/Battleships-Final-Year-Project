package concurrencyPrototypes;

public class ConcurrentPrototype implements Runnable {
    public static int amount = 0;

    public static void main(String[] args) {
        ConcurrentPrototype obj = new ConcurrentPrototype();
        // start new threads running on this object
        Thread thread = new Thread(obj);
        Thread thread2 = new Thread(obj);
        Thread thread3 = new Thread(obj);
        System.out.println("Threads start");
        thread.start();
        thread2.start();
        thread3.start();
    }

    // the code that the threads run
    @Override
    public void run() {
       print();
    }

    // thread-safe code, synchronized meaning no other thread can access it while one thread is running it
    public synchronized void print(){ // simple method to count number of threads and print out current total number
        amount++;
        System.out.println("thread: " + amount);
    }

}
