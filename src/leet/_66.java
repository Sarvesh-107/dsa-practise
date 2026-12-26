package leet;

import java.util.Arrays;

public class _66 {
    static void main() {
        int arr[] = {9};
        if (arr[arr.length - 1] != 9) {
            arr[arr.length - 1] = arr[arr.length - 1] + 1;
        } else {
            arr[arr.length - 1] = 0;
            int c = 1;
            for (int i = arr.length - 2; i >= 0; i--) {
                c++;
                if (arr[i] != 9) {
                    arr[i] = arr[i] + 1;
                    break;
                } else {
                    arr[i] = 0;
//                    if(arr[0]==0){
//                    int arr1[]=new int [c+1];
//                    arr1[0]=1;
//                        System.out.println(Arrays.toString(arr1));
//                    }
                }

            }

            if (arr[0] == 0) {
                int arr1[] = new int[c + 1];
                arr1[0] = 1;
                System.out.println(Arrays.toString(arr1));
            }

            System.out.println(Arrays.toString(arr));

        }
    }
}
