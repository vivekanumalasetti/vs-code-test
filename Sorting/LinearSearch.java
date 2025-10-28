package Sorting;
import java.util.*;

public class LinearSearch {
    //Method to perform the Linear search
    public static void LS(int arr[], int n){
        int MinValue = Integer.MAX_VALUE;

        for(int i=0; i<arr.length; i++){
            MinValue = Math.min(MinValue, arr[i]);
        }

        System.out.println(MinValue);

        // int MinValue = arr[0];
        // for(int i = 0; i<arr.length; i++){
        //     if (MinValue > arr[i] ) {
        //         MinValue = arr[i];
        //     }
        // }

        // System.out.println(MinValue);
    }
    public static void main(String[] args) {
        int arr[] = {2,3,4,-7,8,-11,-31};
        int n = arr.length;

        System.out.print("The smallest nummber in this array is : ");
        LS(arr, n);


    }
}
