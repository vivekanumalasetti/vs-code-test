package Arrays;

import java.util.Scanner;

public class SubArray {

    public static void Subarr(int arr[], int len){
        int NA = 0;
        int sum = 0;
        int max = Integer.MAX_VALUE;
        for(int i = 0; i<len; i++){
            int first = i;
            for(int j=i; j<len; j++){
                int last = j;
                // sum = 0;
                for(int k = first; k <= last; k++){
                    System.out.print(arr[k] + " ");
                    // sum = sum + arr[k];
                }
                System.out.println();
                // System.out.println("The sum of Sub Array is : " + sum);
                // NA++;
                System.out.println();
            }
            System.out.println();

        }
        System.out.print("The total number of times loop is running : ");
        System.out.print(NA);
        System.out.println();
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int arr[] = {2,4,6,8,9};
        int len = arr.length;

        Subarr(arr, len);

    }
}
