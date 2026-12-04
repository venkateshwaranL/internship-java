package in.sp.stringstack.oops.multithreading.thread;

class HomeWork extends Thread {
    @Override
    public void run() {
        while (true){
            System.out.println(getName()+": After you");
        }
    }
}

public class LiveLock {
    public static void main(String[] args) {
        HomeWork hw1 = new HomeWork();
        HomeWork hw2 = new HomeWork();
        hw1.setName("Arjuna");
        hw2.setName("Karna");
        hw1.start();
        hw2.start();
    }
}
