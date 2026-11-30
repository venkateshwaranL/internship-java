package in.sp.stringstack.oops.interfaceprogram;

import in.sp.stringstack.oops.statickeyword.Demo;

interface Calculator02 {

    default void sum(){
        System.out.println("I'm Abstract Method");
    }

    default void details(){
        System.out.println("Some of Notes");
    }

    void add();

    void sub();

    static final int count = 100;
}

class Demo02 implements Calculator02 {
    @Override
    public void add() {
        System.out.println(5 + 26);
    }

    @Override
    public void sub() {
        System.out.println(52 - 2);
    }
}

public class Main02 {
    public static void main(String[] args) {
        Demo02 d = new Demo02();
        System.out.println(Demo02.count);
        //Demo02.count=54;
        d.details();
        d.sum();
    }
}
