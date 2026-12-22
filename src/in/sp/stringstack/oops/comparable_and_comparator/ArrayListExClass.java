package in.sp.stringstack.oops.comparable_and_comparator;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExClass {
    public static void main(String[] args) {
        StudentClass s1 = new StudentClass(22, "Venkatesh", 5.5f);
        StudentClass s2 = new StudentClass(12, "Bala", 5.8f);
        StudentClass s3 = new StudentClass(10,"Saranya",5.0f);
        ArrayList<StudentClass> al = new ArrayList<>();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);

    }
}
