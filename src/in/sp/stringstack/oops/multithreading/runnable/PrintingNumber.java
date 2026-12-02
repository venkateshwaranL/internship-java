package in.sp.stringstack.oops.multithreading.runnable;

public class PrintingNumber implements Runnable{
    @Override
    public void run() {
        System.out.println("Printing Nums Started");
        for (int i = 1; i < 6; i++) {
            System.out.println(i);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Printing Nums Completed");
    }
}
