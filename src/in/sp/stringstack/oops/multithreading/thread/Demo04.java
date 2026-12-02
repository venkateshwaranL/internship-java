package in.sp.stringstack.oops.multithreading.thread;

import java.util.Scanner;

class SingleRun extends Thread {
    @Override
    public void run() {
        String name = getName();
        if (name.equals("ADD")) {
            adding();
        } else if (name.equals("PRINTCHARS")) {
            printChar();
        } else if (name.equals("PRINTNUMS")) {
            printNumber();
        }
    }

    void adding() {
        System.out.println("Adding Activity Started");
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Number 1:");
        int num1 = scan.nextInt();
        System.out.println("Enter the Number 2:");
        int num2 = scan.nextInt();
        System.out.println(num1 + num2);
        System.out.println("Adding Activity Completed");
    }

    void printChar() {
        System.out.println("Printing Chars Started");
        for (int i = 65; i < 70; i++) {
            System.out.println((char) i);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Printing Chars Completed");
    }

    void printNumber() {
        System.out.println("Printing Nums Started");
        for (int i = 1; i < 6; i++) {
            System.out.println(i);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Printing Nums Completed");
    }
}

public class Demo04 {
    public static void main(String[] args) {
        SingleRun add = new SingleRun();
        SingleRun chars = new SingleRun();
        SingleRun nums = new SingleRun();
        add.setName("ADD");
        chars.setName("PRINTCHARS");
        nums.setName("PRINTNUMS");
        add.start();
        chars.start();
        nums.start();
    }
}
