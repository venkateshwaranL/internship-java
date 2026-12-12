package in.sp.stringstack.oops.collectionframework.map.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap hm = new HashMap();
//        hm.put(101,"Rakesh");
//        hm.put(117,"Kiren");
//        System.out.println(hm);
//        hm.put(101,"Rakesh");
//        hm.put("Java",21);
//        hm.put(9.5,true);
//        hm.put('A','B');
//        System.out.println(hm);
//        hm.put(101,"Rakesh");
//        hm.put(102,"Rakesh");
//        System.out.println(hm);
//        hm.put(null,"Anu");
//        hm.put(null,"Ravi");
//        hm.put(201,null);
//        hm.put(202,null);
//        System.out.println(hm);
        hm.put(30,"Rakesh");
        hm.put(10,"Anu");
        hm.put(50,"Meera");
        hm.put(20,"Ravi");
//        System.out.println(hm);
//        for (Object date:hm.entrySet()){
//            System.out.println(date);
//        }
//        Set set = hm.entrySet();
//        System.out.println(set);
//        for (Object data:set){
//            System.out.println(data);
//        }
//        Iterator cursor = hm.entrySet().iterator();
//        while (cursor.hasNext()){
//            System.out.println(cursor.next());
//        }
//        //only key
//        for(Object data : hm.keySet()){
//            System.out.println(data);
//        }
//        Iterator cursor1 = hm.keySet().iterator();
//        while (cursor1.hasNext()){
//            System.out.println(cursor1.next());
//        }
//        //Only Value
//        for(Object data : hm.values()){
//            System.out.println(data);
//        }
//        Iterator cursor2 = hm.values().iterator();
//        while (cursor2.hasNext()){
//            System.out.println(cursor2.next());
//        }
//        System.out.println(hm.put(40,"Venkatesh"));
//        System.out.println(hm);
//        System.out.println(hm.get(30));
//        System.out.println(hm.getOrDefault(99,"Key Not Found"));
        System.out.println(hm.containsKey(10));
        System.out.println(hm.containsValue("Anu"));
        System.out.println(hm.remove(20));
//        System.out.println(hm);
//        System.out.println(hm.putIfAbsent(10,"Venkates"));
        System.out.println(hm.keySet());
        System.out.println(hm.values());
        System.out.println(hm.entrySet());
        System.out.println(hm.size());
    }
}
