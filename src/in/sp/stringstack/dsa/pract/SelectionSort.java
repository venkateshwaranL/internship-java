package in.sp.stringstack.dsa.pract;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {12, 66, 78, 5, 2, 45,};
        for (int i = 0; i <= 1; i++) {
            int min = arr[i];
            int pos = i;
            for (int j = i + 1; j <= arr.length-1; j++) {
                if (arr[j] > min) {
                    min = arr[j];
                    pos = j;
                }
            }
            int temp;
            temp = arr[i];
            arr[i] = arr[pos];
            arr[pos] = temp;
        }
        System.out.print(arr[1]+"");
    }
}
