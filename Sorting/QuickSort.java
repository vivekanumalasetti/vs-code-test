package Sorting;

public class QuickSort {

    // Method to perform Quick Sort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Find pivot element such that arr[low] is greater than elements on the left
            // and smaller than the elements on the right
            int pivotIndex = partition(arr, low, high);
            
            // Recursively sort the sub-arrays
            quickSort(arr, low, pivotIndex - 1);  // Left part
            quickSort(arr, pivotIndex + 1, high); // Right part
        }
    }

    // Partition method to rearrange the array
    public static int partition(int[] arr, int low, int high) {
        int pivot = high;  // Choosing the last element as pivot
        int i = (low - 1);  // Pointer for the smaller element
        
        // Rearranging the elements
        for (int j = low; j < high; j++) {
            if (arr[j] <= arr[pivot]) {
                i++;
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Swap arr[i+1] and arr[high] (or pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;  // Return the partition index
    }

    // Main method to test the quickSort
    public static void main(String[] args) {
        int[] arr = {8, 3, 5, 1, 7};  // Array with 5 elements
        
        System.out.println("Original Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        
        // Call quickSort
        quickSort(arr, 0, arr.length - 1);
        
        System.out.println("\nSorted Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }
}

    

