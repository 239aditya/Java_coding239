import java.util.*;;

public class twoSum2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element A["+i+"]: ");
            arr[i] = sc.nextInt();
        }
        int ans = 0;
        System.out.println("Enter target sum: ");
        int targetsum = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                for (int j2 = j+1; j2 < arr.length; j2++) {
                    if (arr[i]+arr[j]+arr[j2]==targetsum){
                        ans++;
                    }
                }
            }
        }
        System.out.println("There are "+ans+ " pairs");
        sc.close();
    }
}
