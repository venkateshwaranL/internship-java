package in.sp.stringstack.oops.collectionframework.list.arraylist;

import java.util.ArrayList;
import java.util.ListIterator;

public class Demo01 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList(10);
        al.add(100);
        al.add(200);
        al.add(300);
        al.add(400);
        al.add(500);
        System.out.println(al);
        System.out.println(al.size());
        /*
         *   Access the Date in ArrayList
         *   1.for loop
         *   2.for each loop
         *   3.Iterator (using only Forward direction)
         *   4.ListIterator
         * */

//        //for loop
//        for (int i = 0; i < al.size(); i++) {
//            if (i % 2 == 0) {
//                System.out.println(al.get(i) + " is Even");
//            } else {
//                System.out.println(al.get(i) + " is Odd");
//            }
//        }

        //for each loop
//        for(Integer data : al){
////            System.out.println(data);
//            if (data %2==0){
//                System.out.println(data + " is Even");
//            }else {
//                System.out.println(data + " is Odd");
//            }
//        }using for each loop is an error.

        //Iterator
//
//        Iterator cursor = al.iterator();
//        while (cursor.hasNext()) {
//            System.out.println(cursor.next());
//        }

        //ListIterator
        ListIterator cursor1 = al.listIterator(al.size());
        while (cursor1.hasPrevious()) {
            System.out.println(cursor1.previous());
        }

    }

}
