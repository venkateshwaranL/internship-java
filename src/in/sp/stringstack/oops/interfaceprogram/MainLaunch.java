package in.sp.stringstack.oops.interfaceprogram;

interface Student{
    static void personLife(){
      method();
    }
    static void proffesionalLife(){
       method();
    }
    private static void method(){
        System.out.println("I'm Java Student ");
        System.out.println("StringStack Student also..");
    }
}

class College implements Student {

}

public class MainLaunch {
    public static void main(String[] args) {
        Student st = new College();
        Student.personLife();
    }
}
