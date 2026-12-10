package in.sp.stringstack.oops.collectionframework.set;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();
        ts.add(30);
//        ts.add(30);
//        ts.add(30);
//        ts.add(null);
        ts.add(20);
        ts.add(40);
        ts.add(10);
////        ts.add('V');
        ts.add(25);
        ts.add(35);
        ts.add(50);
//        System.out.println(ts);
//        for (Object data : ts){
//            System.out.println(data);
//        }
//        Iterator cursor = ts.iterator();
//        while(cursor.hasNext()){
//            System.out.println(cursor.next());
//        }
//        Iterator cursor = ts.descendingIterator();
//        while (cursor.hasNext()) {
//            System.out.println(cursor.next());
//        }
        /*Accessing throughout
            1.for each
            2.Iterator
            3.DescendingIterator
        */
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.lower(30));
        System.out.println(ts.floor(30));
        System.out.println(ts.higher(30));
        System.out.println(ts.ceiling(30));
        System.out.println(ts.headSet(30));
        System.out.println(ts.tailSet(30));
        System.out.println(ts.subSet(20,40));
        System.out.println(ts.descendingSet());
        System.out.println(ts.pollFirst());
        System.out.println(ts.pollLast());
        System.out.println(ts);
    }
}
