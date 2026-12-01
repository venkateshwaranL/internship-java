package in.sp.stringstack.oops.expectionhandle;

public class Demo09 {
    public static void main(String[] args) {
        disp();
    }
    static void disp(){
       try {
           disp();
       }catch (Error e){
           System.out.println(e.getMessage());
       }
    }
}
