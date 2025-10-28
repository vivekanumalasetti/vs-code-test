package Arrays;

public class AverageOfArray {
    //Method to Find the Average
    public static void Avg(int arr[], int n, int sum){
        for(int i = 0; i<n; i++){
            sum = sum + arr[i];
        }

        double avg = sum / n;
        System.out.print(avg);
        System.out.println();
    }
    
    public static void main(String[] args) {
        int arr[] = {6,2,5,3,1,8};
        int n = arr.length;
        int sum = 0;

        System.out.print("The Average of your array is : ");
        Avg(arr, n, sum);

    }
}
