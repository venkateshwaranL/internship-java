package in.sp.stringstack.oops.expectionhandle;

import java.util.Scanner;

class Alphas {
    void als() throws Exception {
        System.out.println("Connection Established");
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter the Number 1:");
            int num1 = scan.nextInt();
            System.out.println("Enter the Number 2:");
            int num2 = scan.nextInt();
            int result = num1 / num2;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Give Non Zero Number in Alphas Method ");
            throw e;
        } finally {
            System.out.println("Connection Terminated");
        }
    }
}

public class Demo04 {
    public static void main(String[] args) {
        Alphas al = new Alphas();
        try {
            al.als();
        } catch (Exception e) {
            System.out.println("Handle in Main Method");
        }
    }
}
