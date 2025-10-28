package Arrays;

public class EvenNumInDigit {
    //Method to find the  Even number of digits
    public static void EV(int arr[], int n){
        int count1 = 0;
    
        for(int i=0; i<n; i++){
            int count = 0;
            while (arr[i]>0) {
            count++;
            arr[i]= arr[i] / 10;  
            }
            if (count % 2 == 0) {
                count1++;
            }
        }

        System.out.print("The total number of Even digit values in given array : ");
        System.out.println(count1);
        
    }

    public static void main(String[] args) {
        int arr[] = { 1111, 22, 23, 254, 791};
        int n = arr.length;

        EV(arr, n);

    }
}
