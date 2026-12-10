package leet;
import java.util.Scanner;
public class _1281 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum=0;
        int prod=1;
        while (n>=1)
        {
            int dig=n%10;
            sum = sum +dig;
            prod=prod*dig;
            n=n/10;
            System.out.println("hi");
        }
        int result = prod -sum;
        System.out.println(result);
    }
}
