package leet;

public class _1716 {
    static void main() {
        int n=3;
        int a =1;
        float sum=0;

        while(n>=0){
            if(n>7){
              sum = sum + (7/2f)*(2*a+6);
            }
            if(n<7)
            {
                sum=sum +(n/2f)*(2*a+n-1);
            }
            n=n-7;
            a++;
            System.out.println("hi");
        }
        System.out.println(sum);
    }
}
