package Arrays;

public class CountTheDupilicateElements {
        public static void main(String[] args){
        int arr[] = {1,2,2,3,4,4,4,7,9};
        int n = arr.length;
        int count = 0;

        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if ((i != j) && (arr[i] == arr[j])) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
