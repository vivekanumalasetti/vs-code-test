package Sorting;

public class CountingSort {
    //Method to perform the count sort 
    public static void Countsort(int arr[], int n){
        int largest = Integer.MIN_VALUE;

        for(int i=0; i<n; i++) {
            largest = Math.max(largest,arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0; i<n; i++){
            count[arr[i]]++;
        }

        int index = 0;
        for(int i=0; i<count.length; i++){
            while (count[i] > 0) {
                arr[index] = i;
                index++;
                count[i]--;
            }
        }
    }

    //Method for printing the array
    public static void printarr(int arr[], int n){
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int arr[] = {1,4,1,3,2,3,7};
        int n  = arr.length;

        Countsort(arr, n);

        System.out.print("The sorted array : ");

        printarr(arr, n);
    }
}
