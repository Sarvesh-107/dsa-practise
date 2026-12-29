package leet;

import java.util.ArrayList;
import java.util.Arrays;

public class _26 {
    static void main() {
        ArrayList <Integer> result = new ArrayList<>();
        int nums[]={1,2,2,4,4,4,4,5};
        for(int i=0; i< nums.length;i++){
            if( i!= nums.length-1){
                if (nums[i] != nums[i+1] ) {
                    result.add(nums[i]);
                }}
            else result.add(nums[i] );
        }

        int num []= new int[result.size()];
        for(int i=0;i< result.size();i++){
            nums[i]= result.get(i);
        }

    }
}
