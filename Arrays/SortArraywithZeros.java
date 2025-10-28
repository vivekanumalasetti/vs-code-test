package Arrays;

// public class SortArraywithZeros {
//     public static void main(String[] args){
//         int arr[] = {1,2,0,4,3,0,5,0};
//         int n = arr.length;

//         for(int i=1; i<n; i++){
//             if (arr[i-1] > arr[i] || arr[i] == 0) {
//                 int temp = arr[i];
//                 arr[i] = arr[i-1];
//                 arr[i-1] = temp;
//             }
//         }

//         for(int i=0; i<n; i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
// }


import java.util.*;

public class SortArraywithZeros {
    public static void main(String[] args){
        int arr[] = {1, 2, 0, 4, 3, 0, 5, 0};
        int n = arr.length;

        int[] nonZeroArr = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                nonZeroArr[index++] = arr[i];
            }
        }

        Arrays.sort(nonZeroArr, 0, index);

        for (int i = 0; i < n; i++) {
            if (i < index) {
                arr[i] = nonZeroArr[i];
            } else {
                arr[i] = 0;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}


