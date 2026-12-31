package leet;

public class _125 {
    static void main() {
        String s = "A man, a plan, a canal: Panama";
        String a = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        System.out.println(a);
        String reversed = new StringBuilder(a).reverse().toString();
        System.out.println(reversed);
        if(a.equals(reversed)) System.out.println(true);
        else System.out.println(false);
    }
}
