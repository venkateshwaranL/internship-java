package in.sp.stringstack.oops.multithreading.thread;

import java.util.Scanner;

public class Demo01 {
    public static void main(String[] args) throws Exception {
        System.out.println("Adding Activity Started");
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter the Number 1:");
        int num1 = scan.nextInt();
        System.out.println("Enter the Number 2:");
        int num2 = scan.nextInt();
        System.out.println("Adding Activity Completed");

        System.out.println("Printing Chars Started");
        for(int i=65;i<70;i++){
            System.out.println((char)i);
            Thread.sleep(5000);
        }
        System.out.println("Printing Chars Completed");

        System.out.println("Printing Nums Started");
        for(int i=1;i<6;i++){
            System.out.println(i);
            Thread.sleep(5000);
        }
        System.out.println("Printing Nums Completed");
    }
}
