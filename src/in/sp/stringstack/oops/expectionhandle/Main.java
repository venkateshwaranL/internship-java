package in.sp.stringstack.oops.expectionhandle;

import java.util.Scanner;

class Alpha {
    void al() {
        System.out.println("Connection Established");
//        try {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Number 1:");
        int num1 = scan.nextInt();
        System.out.println("Enter the Number 2:");
        int num2 = scan.nextInt();
        int result = num1 / num2;
        System.out.println(result);
//        }catch (ArithmeticException e){
//            System.out.println("Give Non Zero Number and Handle in Alpha Method");
//        }//This one is the Best path to give the try and catch block
        System.out.println("Connection Terminated");
    }
}

class Beta {

    void be() {
        Alpha a = new Alpha();
//        try {
        a.al();
//        } catch (ArithmeticException e) {
//            System.out.println("Give Non Zero Number and Handle in Beta Mehod");
//        }
    }

}

class Gama {
    void ga() {
        Beta b = new Beta();
//        try {
            b.be();
//        } catch (ArithmeticException e) {
//            System.out.println("Give Non Zero Number and Handle in Gama Method");
//        }

    }
}

public class Main {
    public static void main(String[] args) {
        Gama g = new Gama();
        try {
            g.ga();
        } catch (ArithmeticException e) {
            System.out.println("Give Non Zero Number and Handle in Main Method");
        }

    }
}
