package Arrays;

public class AllNegativeKadanas {

    //Function to Perform the Max SubArray
    public static void kadanas(int arr[], int len){
        int CurrSum = 0;
        int MaxSum = Integer.MIN_VALUE;

        for(int i=0; i<len; i++){
            CurrSum = CurrSum + arr[i];
            if (CurrSum < 0) {
                CurrSum = arr[i];
            }

            //Finding the MaxSum
            MaxSum = Math.max(CurrSum,MaxSum);
        }

        System.out.print("The MaxSum of the SubArray is : "+ MaxSum);
        System.out.println();
        System.out.println("The Current Sum  = "+ CurrSum);
        System.out.println();
    }
   
    public static void main(String[] args){
        int arr[] = {-2, -3, -5, -3, -6, -5, -1, -7};
        int len = arr.length;

        kadanas(arr, len);


    }
    
}
