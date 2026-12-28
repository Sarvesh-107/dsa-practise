package leet;

import java.util.ArrayList;
import java.util.Arrays;

public class _189 {
    static void main() {
        int nums []= {1,2,3};
        int k =5;
        int c=0;
        ArrayList <Integer> result= new ArrayList<>();
        while(k>nums.length){
            k=k- nums.length;
        }
        for(int i=nums.length-k;i< nums.length;i++){
            result.add(c,nums[i]);
            c++;
        }
        for(int i=0; i<nums.length-k;i++) {
            result.add(c, nums[i]);
            c++;
        }
        for(int i =0;i< nums.length;i++){
            nums[i]=result.get(i);
        }
        System.out.println(Arrays.toString(nums));
    }
}
