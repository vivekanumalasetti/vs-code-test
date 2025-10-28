package Arrays;

import java.util.Scanner;

public class ReversingArray {

    //Function to perform the Reversing the number
    public static void Rev(int arr[],int len){
        int first = 0;
        int last = len - 1;

        while (first < last) {
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;

            first++;
            last--;
        }
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the Array : ");
        int n = sc.nextInt();

        //Declaring the array
        int arr[] = new int[n];

        //Length 
        int len = arr.length;

        System.out.print("Enter your elements : ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("The array is : ");
        Rev(arr,len);
        for(int i = 0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();

    }
}
