package in.sp.stringstack.oops.expectionhandle;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo03 {
    public static void main(String[] args) {
        System.out.println("Connection Established");
        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter the Numerator");
            int numerator = scan.nextInt();
            System.out.println("Enter the Denominator");
            int denominator = scan.nextInt();
            int result = numerator / denominator;
            System.out.println(result);
            System.out.println("Enter the Array Size:");
            int size = scan.nextInt();
            int[] arr = new int[size];
            System.out.println("Enter the Data to inserted:");
            int data = scan.nextInt();
            System.out.println("Enter the Index Where data to be Inserted");
            int index = scan.nextInt();
            arr[index] = data;
            arr = null;
            System.out.println(arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("Give Non Zero Number");
        } catch (NegativeArraySizeException f) {
            System.out.println("Array size is not Negative Number");
        } catch (InputMismatchException i) {
            System.out.println("Enter the Correct Input Type");
        } catch (ArrayIndexOutOfBoundsException a) {
            System.out.println("Index is out of Bounds");
        } catch (Exception e) {
            System.out.println("Some Problem Occurred");
        }
        System.out.println("Connection Terminated");
    }
}
