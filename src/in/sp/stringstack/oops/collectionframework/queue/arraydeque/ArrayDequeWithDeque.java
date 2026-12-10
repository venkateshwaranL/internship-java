package in.sp.stringstack.oops.collectionframework.queue.arraydeque;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeWithDeque {
    public static void main(String[] args) {
        Deque dq = new ArrayDeque();
        dq.addFirst(10);
        dq.addFirst(20);
        dq.addLast(50);
        dq.addFirst(85);
        System.out.println(dq.pollLast());
    }
}
