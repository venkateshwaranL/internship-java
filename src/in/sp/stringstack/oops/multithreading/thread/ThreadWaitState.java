package in.sp.stringstack.oops.multithreading.thread;

class Queue {
    private int date;

    public boolean assistantOfData = false;

    synchronized public void getDate() {
        if (!assistantOfData) {
            System.out.println("Consumer consumed data:" + date);
            assistantOfData = true;
            notify();
        } else {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    synchronized public void setDate(int date) {
        if (assistantOfData) {
            this.date = date;
            System.out.println("Producer produces data:" + date);
            assistantOfData = false;
            notify();
        } else {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Producer extends Thread {

    Queue q;

    public Producer(Queue q) {
        this.q = q;
    }

    @Override
    public void run() {
        for (int i = 1; ; ) {
            q.setDate(i++);
        }
    }
}

class Consumer extends Thread {

    Queue q;

    public Consumer(Queue q) {
        this.q = q;
    }

    @Override
    public void run() {
        for (; ; ) {
            q.getDate();
        }
    }
}

public class ThreadWaitState {
    public static void main(String[] args) {
        Queue q = new Queue();
        Producer p = new Producer(q);
        Consumer c = new Consumer(q);
        p.setName("Producer");
        c.setName("Consumer");
        p.start();
        c.start();
    }
}
