package in.sp.stringstack.oops.collectionframework.queue.arraydeque;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class ArrayDequeExample {
    public static void main(String[] args) {
        ArrayDeque ad = new ArrayDeque();
        ad.add(10);
        ad.add(20);
        ad.add("10");
        ad.add(20.014500);
//        ad.add(null);
//        ad.add(null);
        ad.add(30);
        ad.add(30);
//        for(Object data : ad){
//            System.out.println(data);
//        }
//        Iterator cursor = ad.iterator();
//        while (cursor.hasNext()){
//            System.out.println(cursor.next());
//        }
        Iterator cursor = ad.descendingIterator();
        while (cursor.hasNext()){
            System.out.println(cursor.next());
        }

//        System.out.println(ad);
    }
}
