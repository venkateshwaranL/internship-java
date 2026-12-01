package in.sp.stringstack.oops.expectionhandle.custom;

import java.util.Scanner;

public class Demo02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ATM atm = new ATM();
        System.out.println("Enter the Pin:");
        try {
            atm.acceptPin(scan.nextInt());
        }catch (Exception v){
//            v.getMessage();
//            System.out.println(v);
//            System.out.println(v.getMessage());
            v.printStackTrace();
        }
    }
}
