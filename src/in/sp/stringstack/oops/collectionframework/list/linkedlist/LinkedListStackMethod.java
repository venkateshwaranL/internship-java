package in.sp.stringstack.oops.collectionframework.list.linkedlist;

import java.util.Deque;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListStackMethod {
    public static void main(String[] args) {
        Deque stack = new LinkedList();
        stack.push("Hello");
        stack.push("How");
        stack.push("are");
        stack.push("you");
        System.out.println(stack);
        ListIterator listIterator = ((LinkedList) stack).listIterator(stack.size());
        while (listIterator.hasPrevious()){
            System.out.println(listIterator.previous());
        }
    }
}
