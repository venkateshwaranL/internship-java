package in.sp.stringstack.oops.collectionframework.queue.blockingqueue;

import java.util.concurrent.ArrayBlockingQueue;

class Producer extends Thread {

    ArrayBlockingQueue ab;

    public Producer(ArrayBlockingQueue ab) {
        this.ab = ab;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i < 5; i++) {
                System.out.println("Trying to insert" + i);
                ab.put(i);
                System.out.println("Data Inserted Succesfully" + i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Customer extends Thread {

    ArrayBlockingQueue ab;

    public Customer(ArrayBlockingQueue ab) {
        this.ab = ab;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            for (int i = 1; i < 5; i++) {
                Object data = ab.take();
                System.out.println("Data Recived" + data);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class ArrayBlockingQueueExample {
    public static void main(String[] args) {
        ArrayBlockingQueue ab = new ArrayBlockingQueue(2);
        Producer p = new Producer(ab);
        Customer c = new Customer(ab);
        p.setName("Producer");
        c.setName("Customer");
        p.start();
        c.start();
    }
}
