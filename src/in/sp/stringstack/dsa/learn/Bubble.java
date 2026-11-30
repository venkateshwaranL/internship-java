package in.sp.stringstack.dsa.learn;

public class Bubble {
    public static void main(String[] args) {
        int[] arr = {45,12,78,65,10};
        for(int i=0;i<= arr.length-2 ;i++){
            for(int j=0;j<= arr.length-2-i;j++){
                if(arr[j]>arr[j+1]){
                    Demo1.swapValue(arr,j,j+1);
                }
            }
        }
        for(int k=0;k< arr.length;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
