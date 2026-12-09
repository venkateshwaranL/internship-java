package in.sp.stringstack.oops.collectionframework.list.linkedlist;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueMethods {
    public static void main(String[] args) {
        Queue queue = new LinkedList();
        queue.offer("Venkatesh");
        queue.offer("Bala");
        queue.offer("Ranga");
        System.out.println(queue);
        System.out.println("---------");
        Object peek = queue.peek();
        System.out.println(peek);
        System.out.println(queue);
        Object confirm = queue.poll();
        System.out.println("---------");
        System.out.println(confirm);
        System.out.println("---------");
        System.out.println(queue);

    }
}
