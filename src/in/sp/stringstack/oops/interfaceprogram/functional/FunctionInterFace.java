package in.sp.stringstack.oops.interfaceprogram.functional;

@FunctionalInterface
interface Display {
    abstract void display01(int a);

//    default void display02() {
//        System.out.println("Hai");
//    }
}
/*
 *   Function interface means we have only one Abstract method and it have default
 *   method , static method , private method and private static method also
 *   but only one abstract method we have in the interface .
 *
 */


public class FunctionInterFace {
    public static void main(String[] args) {
//        Display impClass = new Display() {
//            @Override
//            public void display01() {
//                System.out.println("Hello");
//            }
//        };
//        impClass.display01();
        Display impClass=(int a)->{System.out.println("hello "+a);};
        impClass.display01(10);
    }
}
