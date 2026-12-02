package in.sp.stringstack.oops.multithreading.thread;

import java.util.Scanner;

public class AddingNumber extends Thread {
    @Override
    public void run() {
        System.out.println("Adding Activity Started");
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Number 1:");
        int num1 = scan.nextInt();
        System.out.println("Enter the Number 2:");
        int num2 = scan.nextInt();
        System.out.println(num1+num2);
        System.out.println("Adding Activity Completed");
    }
}
