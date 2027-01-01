package leet;

import java.util.Arrays;

public class _268a {
    static void main() {
        int nums []= {1,2,3,4,0,6};
        Arrays.sort(nums);
        for(int i=0;i<=nums.length;i++){
            if(nums[i]!=i) System.out.println(i);
        }
    }
}
