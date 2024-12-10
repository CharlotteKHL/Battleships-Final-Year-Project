package concurrencyPrototypes;

public class ConcurrentPrototype implements Runnable {
    public static int amount = 0;

    public static void main(String[] args) {
        ConcurrentPrototype obj = new ConcurrentPrototype();
        Thread thread = new Thread(obj);
        Thread thread2 = new Thread(obj);
        Thread thread3 = new Thread(obj);
        System.out.println("Threads start");
        thread.start();
        thread2.start();
        thread3.start();
    }

    public void run() {
       print();
    }

    public synchronized void print(){
        amount++;
        System.out.println("thread: " + amount);
    }

}
