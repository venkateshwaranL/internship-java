package in.sp.stringstack.oops.multithreading.runnable;

public class Demo01 {
    public static void main(String[] args) {
        AddingNumber a = new AddingNumber();
        PrintingNumber p = new PrintingNumber();
        PrintingChar c = new PrintingChar();
        Thread t0 = new Thread(a);
        Thread t1 = new Thread(p);
        Thread t2 = new Thread(c);
        t0.start();
        t1.start();
        t2.start();
//        a.run();
//        p.run();
//        c.run();
    }
}
