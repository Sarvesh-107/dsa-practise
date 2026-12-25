package com.dsa;
class Solution {
    public int reverse(int x) {

        int a = Math.abs(x);
        String limit = "2147483647";
        String str = String.valueOf(a);
        String reversed = new StringBuilder(str).reverse().toString();
        if( reversed.length()==10 && reversed.compareTo("2147483647") > 0   ){
            return 0;
        }
            int num = Integer.parseInt(reversed);
        if(x>=0)
            return num;

        else
            return num*-1;



    }
}