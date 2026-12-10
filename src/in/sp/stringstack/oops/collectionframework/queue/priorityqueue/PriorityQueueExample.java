package in.sp.stringstack.oops.collectionframework.queue.priorityqueue;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();
        pq.add(30);
        pq.add(10);
        pq.add(20);
        pq.add(5);
        pq.add(25);
        pq.add(15);
        System.out.println(pq);
//        for (Object data : pq) {
//            System.out.println(data);
//        }
//        Iterator cursor = pq.iterator();
//        while (cursor.hasNext()) {
//            System.out.println(cursor.next());
//        }

    }
}
