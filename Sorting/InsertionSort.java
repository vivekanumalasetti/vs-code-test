package Sorting;

import java.util.Scanner;

public class InsertionSort {

    //Function for Insertion Sort
    public static void insertionsort(int arr[], int n){
        for(int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i - 1;
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev+1] = arr[prev];
                prev--;
            }

            arr[prev+1] = curr;
        }
    }

    //Printing Function
    public static void PrintArr(int arr[], int n) {
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size : ");
        int input = sc.nextInt();

        int arr[] = new int[input];
        int n = arr.length;

        System.out.print("Enter the values in the given  :  ");
        for(int i = 0; i < input; i++){
            arr[i] =sc.nextInt(); 
        }

        System.out.print("Orginal Array : ");
        PrintArr(arr, n);

        //Insertion Sort
        insertionsort(arr, n);

        System.out.print("Sorted Array : ");
        PrintArr(arr, n);

    }
}
