package Sorting;

public class BubbleSortForSortedArray {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        int n = arr.length;

        for(int i=0; i<n; i++){
            int swapped = 1;
            for(int j=0; j<n-i-1; j++){
                if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

                swapped = 0;
                }
            }

            if (swapped == 0) {
                break;
            }
        }

        System.out.print("[ ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ ", ");
        }
        System.out.println("]");
    }
}
