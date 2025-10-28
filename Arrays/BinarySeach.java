package Arrays;

public class BinarySeach {

    //Function to perform Binary Search
    public static void BS(int arr[], int target, int len) {
        int low = 0;
        int high = len - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                System.out.println("Target found at index: " + mid);
                return;
            }

            if (arr[mid] < target) {
                low = mid + 1;   //search right half
            } else {
                high = mid - 1;  //search left half
            }
        }

        System.out.println("Target not found");
    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        int target = 80;
        int len = arr.length;

        BS(arr, target, len);
    }
}
