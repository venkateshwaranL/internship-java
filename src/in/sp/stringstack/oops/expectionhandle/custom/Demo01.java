package in.sp.stringstack.oops.expectionhandle.custom;

import java.util.Scanner;

class Alpha {
    void al() throws Exception {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter your Age:");
        int age = obj.nextInt();
        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            InvalidAgeException i = new InvalidAgeException();
            throw i;
        }
    }
}

public class Demo01 {
    public static void main(String[] args) {
        Alpha a = new Alpha();
        try {
            a.al();
        } catch (Exception e) {
//            System.out.println(e);
            e.printStackTrace();
        }

    }
}
