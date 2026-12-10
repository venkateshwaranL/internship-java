package in.sp.stringstack.oops.collectionframework.queue.arraydeque;

import java.util.ArrayDeque;
import java.util.Queue;

public class ArrayDequeWithQueue {
    public static void main(String[] args) {
        Queue q = new ArrayDeque();
        q.offer(45);
        q.offer(55);
        q.offer(65);
        System.out.println(q.peek());
        System.out.println(q);
        System.out.println(q.poll());
        System.out.println(q);
    }
}
