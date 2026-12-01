package in.sp.stringstack.oops.expectionhandle;

import java.util.Scanner;

public class Demo05 {
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            scan.nextInt();
        }
    }
}
