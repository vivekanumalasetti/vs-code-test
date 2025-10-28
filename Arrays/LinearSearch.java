package Arrays;

import java.util.*;

public class LinearSearch {

    //Function which can find the Ten number in an array
    public static void linearSec(int arr[], int n, int l,int key){
        for(int i=0; i < l; i++){
            if (arr[i] == key) {
                System.out.print("This place in array the key is present : " + i);
            } 
        }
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

        //Key Value
        System.out.print("Enter the value of Key : ");
        int key = sc.nextInt();


        //What are the elements in an array  
        System.out.print("Enter the elements in an array : ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        linearSec(arr, n, l, key);
        
    }
}

//int arr[] = new int[n];

//for(int i=0; i<n; i++){
// arr[i] = sc.nextInt();
//
//}
