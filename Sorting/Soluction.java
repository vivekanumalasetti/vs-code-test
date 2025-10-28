package Sorting;

import java.util.Scanner;
public class Soluction {
//     public static String compareNM(int n, int m) {
//         String str;
        
//         if(n < m){
//             str = "lesser";
//         } if (n == m) {
//             str = "equal";
//         } if(n > m) {
//             str = "greater";
//         }
        
//         return str;
        
//     }
    
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         int n = sc.nextInt();
//         int m = sc.nextInt();
        
//         compareNM(n,m);
        
//     }
    public static String compareNM(int n, int m) {
        String str;
        
        if (n < m) {
            str = "lesser";
        } else if (n == m) {
            str = "equal";
        } else { // No need to check n > m explicitly since it's the only remaining case
            str = "greater";
        }
        
        return str;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        // Capture the return value and print it
        String result = compareNM(n, m);
        System.out.println(result);
        
        sc.close();
    }
}


