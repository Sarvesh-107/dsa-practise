package com.dsa;

public class max {
    static void main() {
        int arr []={1,2,3,2,5};
        System.out.println( max(arr,1,3));
    }
    static int max(int arr [],int r1,int r2) {
        int max = Integer.MIN_VALUE ;

        for (int i = r1; i <=r2; i++) {
            if (arr[i] > max)
                max = arr[i];
        }
        return max;
    }



}
