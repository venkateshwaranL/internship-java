package in.sp.stringstack.oops.multithreading.runnable;

import java.util.Scanner;

public class AddingNumber implements Runnable{
    @Override
    public void run() {
        try {
            System.out.println("Divide Activity Started");
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter the Number 1:");
            int num1 = scan.nextInt();
            System.out.println("Enter the Number 2:");
            int num2 = scan.nextInt();
            System.out.println(num1/num2);
            System.out.println("Adding Activity Completed");
        }catch (ArithmeticException e){
            System.out.println("Give Non Zero Number");
        }
    }
}
