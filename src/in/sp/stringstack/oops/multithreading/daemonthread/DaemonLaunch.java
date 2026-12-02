package in.sp.stringstack.oops.multithreading.daemonthread;

class Gill extends Thread {
    @Override
    public void run() {
        try {
            BattingCoach ba = new BattingCoach();
            BowlingCoach bo = new BowlingCoach();
            ba.setName("BAC");
            bo.setName("BOC");
            ba.setDaemon(true);
            bo.setDaemon(true);
            ba.start();
            bo.start();
            System.out.println("Gill goes to Ground");
            sleep(3000);
            System.out.println("Gill will do Warm-Up");
            sleep(3000);
            System.out.println("Gill will do Catching");
            sleep(3000);
            System.out.println("Gill will do Batting");
            sleep(3000);
            System.out.println("Gill will do Bowling");
            sleep(3000);
            System.out.println("Gill goes to Hotel");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class BattingCoach extends Thread {
    @Override
    public void run() {
        for (; ; ) {
            System.out.println("Batting Coach in the Ground");
            try {
                sleep(3000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

class BowlingCoach extends Thread {
    @Override
    public void run() {
        for (; ; ) {
            System.out.println("Bowling Coach in the Ground");
            try {
                sleep(3000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

public class DaemonLaunch {
    public static void main(String[] args) {
        Gill g = new Gill();
        g.setName("Gill");
        g.start();
    }
}
