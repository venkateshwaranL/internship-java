package in.sp.stringstack.oops.expectionhandle;

import java.util.Scanner;

public class Demo01 {
    public static void main(String[] args) {
        System.out.println("Connection Established");
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter the Number 1:");
            int num1 = scan.nextInt();
            System.out.println("Enter the Number ");
            int num2 = scan.nextInt();
            int result = num1 /num2;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Give the Non - Zeero IM       ");
        }
        System.out.println("Connection Terminated");
    }
}
