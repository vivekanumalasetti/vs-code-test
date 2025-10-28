package Arrays;

import java.util.*;

public class PrintEvenNum {
        //Function which can print the even numbers in an array
    public static void linearSec(int arr[], int n, int l, int sum){
        for(int i=0; i < l; i++){
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
                sum = sum + arr[i];
            } 
        }
        System.out.println();
        System.out.print("The total sum of even numbers is : ");
        System.out.print(sum);
        System.out.println();

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Which take number of elements in an array from the user
        System.out.print("Enter the number of Elements : ");
        int n = sc.nextInt();

        //Declaring an array
        int arr[] = new int[n];

        //Length of the array
        int l = arr.length;

        //Idel element
        int sum = 0;

        //What are the elements in an array  
        System.out.print("Enter the elements in an array : ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("The Even Numbers in the array : ");
        linearSec(arr, n, l,sum);
        
    }
}
