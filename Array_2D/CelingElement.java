public class CelingElement {
    public static void main(String[] args) {
        int arr[] = {2,3,4,9,14,16,18};
        int target = 15;

        for(int i=0; i<arr.length; i++){
            if (arr[i] >= target) {
                System.out.print(arr[i]);
                System.out.println();
                break;
            }
        }
    }
}
