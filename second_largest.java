import java.util.*;

public class second_largest {

    public static int findmax(int [] arr){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements in the array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element A["+i+"]");
            arr[i] = sc.nextInt();
        }
        int max = findmax(arr);
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]== max){
                arr[i] = Integer.MIN_VALUE;
            }
        }

        int secontMax = findmax(arr);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(secontMax);
        sc.close();
    }
}
