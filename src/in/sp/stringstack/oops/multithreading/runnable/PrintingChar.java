package in.sp.stringstack.oops.multithreading.runnable;

public class PrintingChar implements Runnable{
    @Override
    public void run() {
        System.out.println("Printing Chars Started");
        for(int i=65;i<70;i++){
            System.out.println((char)i);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Printing Chars Completed");
    }
}
