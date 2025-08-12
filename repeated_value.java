import java.util.*;

public class repeated_value {

    static int findunique(int[] arr){
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]==arr[j]){
                    return (arr[i]);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = -1;
        int [] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element A["+i+"]");
            arr[i] = sc.nextInt();
        }
        ans = findunique(arr);
        System.out.println(ans);
        sc.close();
    }
}
