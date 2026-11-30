package in.sp.stringstack.dsa.learn;

public class LearnArrayClass {
    public static void main(String[] args) {
        CommonArraysMethods cam = new CommonArraysMethods();
        int[] arr = {12,32,56,48,2};
        System.out.println("Before ...");
        cam.printStatement(arr);
        System.out.println("ClockWise ...");
        cam.rotateClockWise(arr , 1);
        cam.printStatement(arr);
        cam.rotateAntiClockWise(arr,1);
        System.out.println("AntiClockWise ...");
        cam.printStatement(arr);


    }
}
