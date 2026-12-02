package in.sp.stringstack.oops.multithreading.thread;

public class ThreadDetailsMethods {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
//        System.out.println(t.getId());//use to get the thread id but its Deprecated
//        System.out.println(t.getName());//return the thread name
//        System.out.println(t.getPriority());//return priority value
//        System.out.println(t.getThreadGroup());//its return the name and maxPriority
//        System.out.println("Before the changing the Default name");
//        System.out.println(t.getName());
//        System.out.println("After set the name to the Thread");
//        t.setName("StringStack");//use to set name to thread
//        System.out.println(t.getName());
        System.out.println("Before the changing the Priority");
        System.out.println(t.getPriority());
        System.out.println("After changing the Priority");
        t.setPriority(8);
        System.out.println(t.getPriority());
    }
}
