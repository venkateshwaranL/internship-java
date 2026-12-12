package in.sp.stringstack.oops.collectionframework;

import java.util.ArrayList;

public class ExampleProblem {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        al.add("Venkatesh");
        al.add("Saranya");
//        al.add(40);
//        al.add(50);
        System.out.println(al);

        for (String data : al) {
//            String s = (String) data;
//            System.out.println(s.toUpperCase());
            System.out.println(data.toUpperCase());
        }

    }
}
