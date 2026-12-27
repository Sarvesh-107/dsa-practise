package leet;
import java.util.ArrayList;

public class _989 {

    static void main() {

        int arr[] = {1, 2, 3, 4};
        int k = 1234;
        int i = 1;
        int carry = 0;
        ArrayList<Integer> result = new ArrayList<>();

        while (k > 0 || arr.length - i >= 0 || carry > 0) {
            int total = k % 10 + carry;

            if (arr.length - i >= 0) {
                total = total + arr[arr.length - i];
            }

            result.add(0, total % 10);
            carry = total / 10;

            i++;
            k = k / 10;
        }
        System.out.println(result);
    }
}