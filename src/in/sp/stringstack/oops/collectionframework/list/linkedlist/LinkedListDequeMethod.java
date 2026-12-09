package in.sp.stringstack.oops.collectionframework.list.linkedlist;

import java.util.Deque;
import java.util.LinkedList;

public class LinkedListDequeMethod {
    public static void main(String[] args) {
        Deque dq = new LinkedList();
        dq.addFirst(20);
        dq.addLast(45);
        dq.addFirst(78);
        System.out.println(dq);

    }
}
