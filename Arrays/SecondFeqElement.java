// package Arrays;
// import java.util.*;

// public class SecondFeqElement{
//     public static void secondMostfreq(int n, int arr[]){

//         int l = arr.length;
//         int maxFreq = 0, secondMaxFreq = 0;
//         int mostFreq = -1, secondMostFreq = -1;

//         for (int i = 0; i < l; i++) {
//             int count =z 1;

//             // Skip duplicates
//             boolean alreadyCounted = false;
//             for (int j = 0; j < i; j++) {
//                 if (arr[j] == arr[i]) {
//                     alreadyCounted = true;
//                     break;
//                 }
//             }
//             if (alreadyCounted) continue;

//             // Count frequency
//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] == arr[i]) {
//                     count++;
//                 }
//             }

//             // Update most and second most frequent
//             if (count > maxFreq) {
//                 secondMaxFreq = maxFreq;
//                 secondMostFreq = mostFreq;
//                 maxFreq = count;
//                 mostFreq = arr[i];
//             } else if (count > secondMaxFreq && count < maxFreq) {
//                 secondMaxFreq = count;
//                 secondMostFreq = arr[i];
//             }
//         }

//         if (secondMostFreq != -1)
//             System.out.println("Second most frequent element: " + secondMostFreq +
//                                " (Frequency: " + secondMaxFreq + ")");
//         else
//             System.out.println("No second most frequent element found.");

//     }
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter the number of elements : ");
//         int n = sc.nextInt();

//         int arr[] = new int[n];

//         System.out.print("Enter the elements : ");
//         for(int i=0; i<n; i++){
//             arr[n] = sc.nextInt();
//         }

//         secondMostfreq(n,arr[]);

//     }
// }
