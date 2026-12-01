package in.sp.stringstack.oops.expectionhandle;

public class Demo07 {
    public static void main(String[] args) {
        for (int i = 65; i < 70; i++) {
            System.out.println((char) i);
            try {
                Thread.sleep(3000);
            } catch (Exception e) {
                System.out.println("Handle");
            }

        }
    }
}
