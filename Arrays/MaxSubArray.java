package Arrays;

public class MaxSubArray {
    //Function to perform the max Sum 
    public static void maxsum(int arr[]){
        int CurrSum = 0;
        int MaxValue = Integer.MIN_VALUE;
        int prefix [] = new int[arr.length];

        prefix[0] = arr[0];
        for(int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int i=0; i<arr.length; i++){
            for(int j=1; j<arr.length; j++){
                if (i == 0) {
                    CurrSum = prefix[j];
                } else {
                    CurrSum = prefix[j] - prefix[i-1];
                }
            }

            if (MaxValue < CurrSum) {
                MaxValue = CurrSum;
            }
        }

        System.out.print(MaxValue);
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {2,6,9,-3,4,-5,10};

        maxsum(arr);

    }
}
