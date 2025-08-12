import java.util.*;

public class twoSum{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in tha array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        int i,ans = 0;
        for(i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target sum: ");
        int targetSum = sc.nextInt();
        for (int k = 0; k < arr.length; k++) {
            for (int k2 = k; k2 < arr.length; k2++) {
                if (arr[k]+arr[k2]== targetSum){
                    ans++;
                }
            }
        }
        System.out.println("Number of pairs are "+ ans);
        sc.close();
    }
}
