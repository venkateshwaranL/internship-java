package in.sp.stringstack.oops.collectionframework.queue.arraydeque;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeWithStack {
    public static void main(String[] args) {
        Deque stack = new ArrayDeque();
        stack.push("Venkatesh");
        stack.push("is");
        stack.push("name");
        stack.push("My");
        System.out.println(stack);
    }
}
