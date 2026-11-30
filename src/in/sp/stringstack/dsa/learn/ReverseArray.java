package in.sp.stringstack.dsa.learn;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {12,75,98,3,45};
        CommonArraysMethods cm = new CommonArraysMethods();
        System.out.println("Before Reverse");
        cm.printStatement(arr);
//        for(int i= arr.length-1;i>=0;i--){
//            System.out.print(arr[i]+" ");
//        }
        int first = 0;
        int last = arr.length-1;
        while(first<last){
            if(first!=last){
                int temp = arr[first];
                arr[first] = arr[last];
                arr[last] = temp;
                first++;
                last--;
            }
        }
        cm.printStatement(arr);
    }
}
