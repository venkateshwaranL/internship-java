package in.sp.stringstack.oops.multithreading.thread;

class Works extends Thread {
    @Override
    public void run() {
        synchronized ("Java"){
            while (true){
                System.out.println(getName()+" uses it");
            }
        }
    }
}

public class Starvation {
    public static void main(String[] args) {
       Works w1 = new Works();
       Works w2 = new Works();
       w1.setName("Venkatesh");
       w2.setName("Saranya");
       w1.start();
       w2.start();
    }
}
