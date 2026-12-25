package com.dsa;

import java.lang.reflect.Array;
import java.util.Arrays;
public class swap1 {
    static void main() {
        int arr[] = {1,2,3,4};
        //System.out.println(Arrays.toString(arr));
        rev(arr);
    }
            static void swap(int [] arr , int index1, int index2){
            int temp = arr[index1];
            arr[index1]=arr[index2];
            arr[index2]=temp;
        }
        static void rev(int arr[]){
        int s= 0;
        int e =arr.length-1;
        while(s<e){
            swap(arr,s,e);
            s++;
            e--;
        }
            System.out.println(Arrays.toString(arr));
        }

    }

