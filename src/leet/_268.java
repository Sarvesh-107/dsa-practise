package leet;

import java.util.ArrayList;

public class _268 {
    static void main() {
    int nums [] = {1,2,3,4,0};
        ArrayList <Integer> hi = new ArrayList<>();

        for(int i=0;i< nums.length;i++){
            hi.add(nums[i]);
        }
        for(int i=0;i<=nums.length;i++){
            boolean b = hi.contains(i);
            if(b==false) System.out.println(i);;

        }
    }
}
