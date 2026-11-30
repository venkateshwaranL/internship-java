package in.sp.stringstack.oops.project.no_oops;

import in.sp.stringstack.oops.poly.Launch;

import java.util.Scanner;

class Square {
    float area;
    float length;

    void acceptInput() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Length: ");
        length = scan.nextFloat();
    }

    void calculateArea() {
        area = length * length;
    }

    void display() {
        System.out.println("Area of Square: " + area);
    }
}

class Rectangle {
    float area;
    float length;
    float breath;

    void acceptInput() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Lenght:");
        length = scan.nextFloat();
        System.out.println("Enter the Breath");
        breath = scan.nextFloat();
    }

    void calculateArea() {
        area = length * breath;
    }

    void display() {
        System.out.println("Area of Rectangle: " + area);
    }
}

class Circle {
    float area;
    float radius;

    void acceptInput() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Radius:");
        radius = scan.nextFloat();
    }

    void calculateArea() {
//        area =(float)3.142*radius*radius;or
//        area = 3.142F*radius*radius;
//        area = (float) Math.PI * radius * radius;
        area = (float) (Math.PI * Math.pow(radius, 2));
    }

    void display() {
        System.out.println("Area of Circle :" + area);
    }

}

public class LaunchMain {
    public static void main(String[] args) {
        Square s = new Square();
        Rectangle r = new Rectangle();
        Circle c = new Circle();
        s.acceptInput();
        s.calculateArea();
        s.display();

        r.acceptInput();
        r.calculateArea();
        r.display();

        c.acceptInput();
        c.calculateArea();
        c.display();
    }
}