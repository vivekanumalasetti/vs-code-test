package Strings;

import java.util.HashMap;

public class TwoSum {

    //Method to perform the sum of two
    public static int[] sum(int arr[],int target){
        int sum = 0;
        int n = arr.length;
        //Declartion of a HashMap
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            sum = target - arr[i];
            if (map.containsKey(sum)) {
                return new int[]{map.get(sum),i};
            }
            map.put(arr[i],i);
        }

        return null;
    }

    

    public static void main(String[] args) {
        int arr[] = {3,2,4};
        int target = 6;

        int[] result = sum(arr, target);
        if (result != null) {
            System.out.print("["+ result[0]+ "," + result[1]+ "]");
        } else{
            System.out.print("Invalid output");
        }

        System.out.println();


    }
}
