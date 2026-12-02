package in.sp.stringstack.oops.multithreading.synchron;

class BathRoom {
    synchronized public void use() {
        try {
            Thread t = Thread.currentThread();
            String name = t.getName();
            System.out.println(name + " has Entered the BathRoom");
            Thread.sleep(5000);
            System.out.println(name + " Using the BathRoom");
            Thread.sleep(5000);
            System.out.println(name + " exited from BathRoom");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Boy extends Thread {
    BathRoom ba;

    public Boy(BathRoom ba) {
        this.ba = ba;
    }

    @Override
    public void run() {
        ba.use();
    }
}

class Girl extends Thread {

    BathRoom ba;

    public Girl(BathRoom ba) {
        this.ba = ba;
    }

    @Override
    public void run() {
        ba.use();
    }
}

class Others extends Thread {

    BathRoom ba;

    public Others(BathRoom ba) {
        this.ba = ba;
    }

    @Override
    public void run() {
        ba.use();
    }
}

public class Demo01 {
    public static void main(String[] args) {
        BathRoom ba = new BathRoom();
        Boy b = new Boy(ba);
        Girl g = new Girl(ba);
        Others o = new Others(ba);
        b.setName("Boy");
        g.setName("Girl");
        o.setName("Others");
        b.start();
        g.start();
        o.start();
    }
}
