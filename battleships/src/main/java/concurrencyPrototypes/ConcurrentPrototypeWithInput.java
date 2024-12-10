package concurrencyPrototypes;

import java.util.Scanner;

public class ConcurrentPrototypeWithInput implements Runnable {
    public static int amount = 0;
    public static int input = 0;
    public Scanner scanner = new Scanner(System.in);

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
       scan();
       print();
    }

    public synchronized void scan(){
        input = scanner.nextInt(); 
    }

    public synchronized void print(){
        System.out.println("thread: " + amount + " output: " + input);
        amount++;
    }

}