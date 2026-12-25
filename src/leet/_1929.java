package leet;

import java.util.Arrays;

public class _1929 {
    static void main() {
        int arr[]= {1,2,1};
        int arr1 [] = new int[arr.length*2];
        for(int i=0;i< arr.length;i++){
            arr1[i]=arr[i];
            arr1[arr.length+i]=arr[i];
        }
    /*  for(int j=0;j< arr.length;j++){
            int x=arr.length;
            arr1[x]=arr[j];
            x++;
        }
     */
        System.out.println(Arrays.toString(arr1));
    }
}
