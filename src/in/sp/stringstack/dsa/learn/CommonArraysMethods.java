package in.sp.stringstack.dsa.learn;

public class CommonArraysMethods {


    void swapValue(int[] arr, int value1, int value2) {
        int temp;
        temp = arr[value1];
        arr[value1] = arr[value2];
        arr[value2] = temp;
    }

    void printStatement(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("]");
    }

    void rotateClockWise(int[] arr, int n) {
        for (int k = 1; k <= n; k++) {
            int last = arr[arr.length - 1];
            for (int i = arr.length - 1; i > 0; i--) {
                arr[i] = arr[i - 1];
            }
            arr[0] = last;
        }
    }

    void rotateAntiClockWise(int[] arr, int n) {
        for (int k = 1; k <= n; k++) {
            int first = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = first;
        }
    }
}
