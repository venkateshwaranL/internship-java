package in.sp.stringstack.oops.expectionhandle;

class Alpha02{
    void als() throws Exception {
        System.out.println("Connection Est");
        int res = 100/0;
        System.out.println("Connection Terminated");
    }
}

public class Demo06 {
    public static void main(String[] args) {
        Alpha02 al = new Alpha02();
        try {
            al.als();
        }catch (Exception e){
            System.out.println("Handling in Main Method");
        }finally {
            System.out.println("Ducking of the Exception Handling in Main Method");
        }
    }
}
