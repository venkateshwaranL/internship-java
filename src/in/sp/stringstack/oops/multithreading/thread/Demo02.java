package in.sp.stringstack.oops.multithreading.thread;

public class Demo02 {
    public static void main(String[] args) {
        AddingNumber a = new AddingNumber();
        PrintingChar p = new PrintingChar();
        PrintingNumber c = new PrintingNumber();
        a.run();
        p.run();
        c.run();
    }
}
