package Sorting;

import java.util.Scanner;

public class SelectionSort {

    //Function to Sort the Array using Selection Sorting
    public static void selectionsort(int arr[],int n) {

        for(int i = 0; i < n; i++) {
            int minIndex = i;
            for(int j = i+1; j < n; j++){
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    //Printing the Array
    public static void PrintArr(int arr[], int n) {
        for(int i = 0; i < n ; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Number of input to be taken from user
        System.out.print("Enter the no of elements in an array : ");
        int input = sc.nextInt();
        int arr[] = new int[input];
        int n = arr.length;

        System.out.print("Enter the Array values : ");
        for(int i = 0; i < input; i++) {
           arr[i] = sc.nextInt();
        }

        // System.out.print("The Values of an array : ");
        // for(int i = 0; i < input; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();


        //Printing the Array
        System.out.print("The Orginal Array  : ");
        PrintArr(arr, n);

        //Selection Sort
        selectionsort(arr, n);

        //Printing the Sorted Array
        System.out.print("The Sorted Array : ");
        PrintArr(arr, n);
    }
}
