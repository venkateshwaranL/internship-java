package in.sp.stringstack.oops.collectionframework;

import java.util.TreeSet;

public class GenericsInJava {
    public static void main(String[] args) {
        /*
        * System.out.println("Before Generics Include");
        TreeSet ts = new TreeSet();
        ts.add(420);
        ts.add('V');
        System.out.println(ts);
        *
        * <> -> Diamond Operator.
        * <> is Generics
        * */
        System.out.println("After Generics Include");
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(420);
        ts.add(200);//incompatible types:char cannot be converted to java.lang.Integer
        System.out.println(ts);
    }
}
