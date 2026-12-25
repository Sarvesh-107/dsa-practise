package leet;

public class _7 {
    static void main() {
        int num = -123;
        int a = Math.abs(num);
        String str = String.valueOf(a);
        String reversed = new StringBuilder(str).reverse().toString();
        if(num>0){
            System.out.println(reversed);
        }
        if(num<0){
            System.out.println("-"+reversed);
        }

    }
}
