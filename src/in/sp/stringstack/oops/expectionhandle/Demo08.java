package in.sp.stringstack.oops.expectionhandle;

import java.util.Scanner;

public class Demo08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        try {
            int res = scan.nextInt() / scan.nextInt();
        } catch (Exception e) {
            System.out.println(e);
            System.out.println(e.getMessage());
//            System.out.println(e.printStackTrace());
            e.printStackTrace();
        }
    }
}
