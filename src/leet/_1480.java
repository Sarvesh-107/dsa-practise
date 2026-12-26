package leet;

import java.util.Arrays;

public class _1480 {
    static void main() {
        int [] arr= {1,2,3,4};
        int [] arr1 = new int[arr.length];
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        arr1[i]=sum;
            System.out.println(sum);
        }
        System.out.println(Arrays.toString(arr1));
    }
}
