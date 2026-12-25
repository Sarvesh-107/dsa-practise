package leet;

public class _1 {
    static void main() {
        int arr[]={1,2,3,4,5,6};
        int target=11;
        for(int i=0;i<arr.length;i++){
          int x=arr[i];
          int rem=target-x;
            for(int j=0;i<arr.length;i++){
                if(arr[j]==rem)
                {
                    System.out.println("hii");
                }
            }
        }

    }
}
