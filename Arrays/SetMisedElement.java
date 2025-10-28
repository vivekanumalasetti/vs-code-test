package Arrays;

public class SetMisedElement {
    public static void main(String[] args){
        // int arr[] = {3,1,3};
        int arr[] = {4,2,3,6,1,1};
        int n = arr.length;

        int SmallElement = arr[0];
        int LargestElement = arr[0];
        int count = 0;


        for(int i=1; i<n; i++){  //For finding smallest element
            if (arr[i-1] > arr[i]) {
                SmallElement = arr[i];
            }
        }

        for(int i=1; i<n; i++){
            if (arr[i-1] > arr[i]) {
                LargestElement = arr[i-1];
            }
        }

        int MissingValue = LargestElement - SmallElement;

        System.out.println(MissingValue);
    }
}
