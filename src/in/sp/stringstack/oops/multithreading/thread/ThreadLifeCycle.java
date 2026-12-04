package in.sp.stringstack.oops.multithreading.thread;

class Warrior extends Thread {
    String res1 = "Brahmastra";
    String res2 = "Sarpastra";
    String res3 = "Pashupastra";

    @Override
    public void run() {
        String name = getName();
        if (name.equals("Arjuna")) {
            arjuna();
        } else {
            karna();
        }
    }

    public void arjuna() {
        try {
            sleep(5000);
            synchronized (res1) {
                System.out.println("Arjuna has acquired" + res1);
                sleep(5000);
                synchronized (res2) {
                    System.out.println("Arjuna has acquired" + res2);
                    sleep(5000);
                    synchronized (res3) {
                        System.out.println("Arjuna has acquired" + res3);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void karna()  {
        try {
            sleep(5000);
            synchronized (res1) {
                System.out.println("Karna has acquired" + res1);
                sleep(5000);
                synchronized (res2) {
                    System.out.println("Karna has acquired" + res2);
                    sleep(5000);
                    synchronized (res3) {
                        System.out.println("Karna has acquired" + res3);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

public class ThreadLifeCycle {
    public static void main(String[] args) {
        Warrior w1 = new Warrior();
        Warrior w2 = new Warrior();
        w1.setName("Arjuna");
        w2.setName("Karna");
        w1.start();
        w2.start();
    }
}
