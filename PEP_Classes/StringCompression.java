package PEP_Classes;
import java.util.*;

public class StringCompression {
    public static void strcompression(String word, int n){
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++){
            Integer count = 1;
            while (i < n - 1 && word.charAt(i) == word.charAt(i+1)) {
                count++;
                i++;
            }
            sb.append(word.charAt(i));
            if (count > 1) {
                sb.append(count.toString());
            }
        }

        System.out.println(sb.toString());
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the word : ");
        String word = sc.nextLine(); // string word = aaabbccc

        int n = word.length();

        strcompression(word, n);



    }
}
