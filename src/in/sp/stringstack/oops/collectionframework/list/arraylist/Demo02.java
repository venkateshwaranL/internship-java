package in.sp.stringstack.oops.collectionframework.list.arraylist;

import java.util.ArrayList;

public class Demo02 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
//        al.add(1,50);
//        System.out.println(al.get(1));
//        System.out.println(al);
//        al.set(0,50);
//        al.remove(0);
//        System.out.println(al.size());
//        System.out.println(al);
//        System.out.println(al.isEmpty());
//        System.out.println(al.contains(40));
//        System.out.println(al.indexOf(20));
//        System.out.println(al.lastIndexOf(20));
//        al.clear();
        System.out.println("-----------");
//        System.out.println(al);
//        System.out.println(al.isEmpty());
        ArrayList al2 = new ArrayList();
        al2.add(30);
        al2.add(40);
        al2.add(300);
        al2.add(400);
        al2.add(500);
//        al.addAll(al2);
//        System.out.println("ArrayList 1 "+al);
//        al2.addAll(1,al);
//        System.out.println("ArrayList 2 "+al2);
//        al.removeAll(al2);
//        System.out.println("ArrayList removeAll 1 "+al);
        al.retainAll(al2);
        System.out.println("ArrayList RetainAll"+al);
    }
}
