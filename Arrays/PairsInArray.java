package Arrays;

import java.util.Scanner;

public class PairsInArray {

    //Function to pair the elements in an array
    public static void pair(int arr[],int len){
        for(int i = 0; i<len; i++){
            int curr = arr[i];
            for(int j = i+1; j < len; j++){
                System.out.print("(" + curr + "," + arr[j]+ ")");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int len = arr.length;
        
        System.out.print("Enter the elements : ");
        for(int i = 0; i<len; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Your pairs are : ");
        pair(arr, len);


    }
}
