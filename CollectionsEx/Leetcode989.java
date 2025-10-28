package CollectionsEx;

public class Leetcode989 {

    public static void main(String[] args) {

        int num[] = {2,7,4};
        int k = 181;
        int sum=0;

        for(int i =0; i<num.length ;i++) {
           sum=  num[i] ;
           if( num[i] == num.length-1) {
           continue;

           }else {
            sum = sum * 10;
           }

        }

        sum = sum + k;

        int c =0;

        for(int i= num.length -1 ;i >= 0;i--) {

            c = sum % 10;

            num[i] =c ;
        }

        for(int i=0;i<num.length;i++) {
            System.out.print("[" + num[i] + ","); 
        }

        System.out.print("]");
        

    }


}

// import java.util.*;

// class Solution {
//     public List<Integer> addToArrayForm(int[] num, int k) {
//         List<Integer> result = new ArrayList<>();
//         int i = num.length - 1;
//         int carry = 0;

//         while (i >= 0 || k > 0) {
//             int n = i >= 0 ? num[i] : 0;  // current digit of num
//             int sum = n + (k % 10) + carry;
//             carry = sum / 10;
//             result.add(sum % 10);
//             k /= 10;
//             i--;
//         }

//         if (carry > 0) {
//             result.add(carry);
//         }
