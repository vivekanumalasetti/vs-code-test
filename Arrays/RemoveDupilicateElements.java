package Arrays;

public class RemoveDupilicateElements {
    public static void main(String[] args){
        int arr[] = {1,2,2,3,4,4,4,7,9};
        int n = arr.length;
        System.out.print(arr[0]+ " ");

        for(int i=1; i<n; i++){
            if(arr[i-1] == arr[i]){
                continue;
            } else{
                System.out.print(arr[i]+ " ");
            }
        }

        System.out.println();
    }
}
