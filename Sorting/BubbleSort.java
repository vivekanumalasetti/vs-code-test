package Sorting;

public class BubbleSort {

    //Function to sort the Array throught Bubble Sort
    public static void bubblesort(int arr[], int n) {
        //Running loop to check the conditions
        for(int i = 0; i < n; i ++) {
            for(int j = 0 ; j < n - i -1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void PrintArr(int arr[], int n) {
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {25, 15, 5, 10, 35, 55, 45};
        int n = arr.length;

        //printing the orginal array
        System.out.print("Orginal Array : ");
        PrintArr(arr, n);

        //Bubble Sorting
        bubblesort(arr, n);

        //Printing the Sorted array
        System.out.print("Sorted Array : ");
        PrintArr(arr, n);


    }
}
