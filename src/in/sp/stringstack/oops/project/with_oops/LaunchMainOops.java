package in.sp.stringstack.oops.project.with_oops;

import java.util.Scanner;

abstract class Shape {
    float area;

    abstract void acceptInput();

    abstract void calculateArea();

    void displayArea() {
        System.out.println("Area is :" + area);
    }
}

class Square extends Shape {
    float length;

    @Override
    void acceptInput() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Length");
        length = scan.nextFloat();
    }

    @Override
    void calculateArea() {
        area = length * length;
    }

    @Override
    void displayArea() {
        super.displayArea();
    }
}

public class LaunchMainOops {
    public static void main(String[] args) {

    }
}
