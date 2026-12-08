package in.sp.stringstack.oops.collectionframework.list.arraylist;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFastAndFailSafe {
    public static void main(String[] args) {
//        ArrayList al = new ArrayList();
//        al.add("Venkatesh");
//        al.add("Bala");
//        al.add("Ranga");
//        Iterator cursor = al.iterator();
//        while (cursor.hasNext()){
//            System.out.println(cursor.next());
//            al.add("Saranya");
//        }// Error : ConcurrentModificationException
        CopyOnWriteArrayList al = new CopyOnWriteArrayList();
        al.add("Venkatesh");
        al.add("Bala");
        al.add("Ranga");
        Iterator cursor = al.iterator();
        while (cursor.hasNext()) {
            System.out.println(cursor.next());
            al.add("Saranya");
        }
        System.out.println(al);
    }
}
