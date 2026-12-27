package com.dsa;

import java.sql.Struct;
import java.util.Arrays;

public class L9q1 {
    static void main() {
        String s ="sarvesh";
        char target = 'h';
        System.out.println(search(s,target));

    }
    static boolean search(String s, char target){

        for(int i=0; i<s.length();i++){
            if(s.charAt(i)==target)
                return true;
        }
        return false;
    }
}
