package in.sp.stringstack.oops.multithreading.synchron;

class Alpha extends Thread {
    @Override
    public void run() {
        String name = getName();
        System.out.println(name + " started to execute");
        try {
            sleep(2000);
            System.out.println(name + " is execute statement 4");
            sleep(2000);
            System.out.println(name + " is execute statement 5");
            sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println(name + " has completed the execution");

    }
}

public class Demo02 {
    public static void main(String[] args) throws Exception {
        System.out.println("Main Thread Started to Executed");
        System.out.println("Main Thread is Executing statement-2");
        System.out.println("Main Thread is Executing statement-3");
        Alpha a = new Alpha();
        a.start();
        a.setName("Alpha Thread");
        a.join();
        System.out.println("Main Thread is Executing statement-4");
        System.out.println("Main Thread is Executing statement-5");
        System.out.println("Main Thread is Completed Executing");
    }
}
