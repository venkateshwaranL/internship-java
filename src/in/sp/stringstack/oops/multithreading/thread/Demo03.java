package in.sp.stringstack.oops.multithreading.thread;

class First extends Thread {
    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println(t.getName() + ", " + t.getPriority());
    }
}

class Second extends Thread {
    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println(t.getName() + ", " + t.getPriority());
    }
}

public class Demo03 {
    public static void main(String[] args) {
        First f = new First();
        Second s = new Second();
        Thread t = Thread.currentThread();
        System.out.println(t);
        f.start();
        s.start();
    }
}
