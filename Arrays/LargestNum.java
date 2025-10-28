package Arrays;
import java.util.*;

public class LargestNum {

    // Function to find the largest number in the given array
    public static void LargArr(int arr[], int n, int l, int largest) {
        for (int i = 0; i < l; i++) {
            if (largest < arr[i]) {
                largest = arr[i];  // Correctly assign arr[i] to largest
            }
        }
        System.out.print(largest);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int l = arr.length;
        int largest = Integer.MIN_VALUE;

        System.out.print("Enter the elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("The largest element in the array is: ");
        LargArr(arr, n, l, largest);
    }
}
