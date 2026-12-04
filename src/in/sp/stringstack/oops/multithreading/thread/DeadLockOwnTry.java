package in.sp.stringstack.oops.multithreading.thread;

class Work extends Thread {

    String res1 = "Frontend";
    String res2 = "Backend";
    String res3 = "DataBase";

    @Override
    public void run() {
        String name = getName();
        if (name.equals("Venkates")) {
            details();
        } else {
            details();
        }
    }

    public void details() {
        try {
            sleep(3000);
            synchronized (res1) {
                System.out.println(getName() + " has acquired " + res1);
                sleep(3000);
                synchronized (res2) {
                    System.out.println(getName() + "Arjuna has acquired " + res2);
                    sleep(3000);
                    synchronized (res3) {
                        System.out.println(getName() + "Arjuna has acquired " + res3);
                        sleep(3000);
                    }
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

public class DeadLockOwnTry {
    public static void main(String[] args) {
        Work w1 = new Work();
        Work w2 = new Work();
        w1.setName("Venkatesh");
        w2.setName("Saranya");
        w1.start();
        w2.start();
    }
}
