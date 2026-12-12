package in.sp.stringstack.oops.collectionframework.set.linkedhashset;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        LinkedHashSet lhs = new LinkedHashSet();
        lhs.add(100);
        lhs.add(45);
        lhs.add(23);
        lhs.add(7);
        lhs.add(55);
        lhs.add(14);
        System.out.println(lhs);
        Object clone = lhs.clone();
        System.out.println(clone);
    }
}
