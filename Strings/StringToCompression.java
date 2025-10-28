package Strings;

import java.util.Scanner;

public class StringToCompression {

    //Method to perform the Compresssion //aabbccdd to a3b2c2d2
    public static void comp(String str, int n){
        StringBuilder sb = new StringBuilder("");

        for(int i=0; i<n; i++){
            Integer count = 1;

            while(i<n - 1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(str.charAt(i));

            if(count > 1){
                sb.append(count.toString());
            }    

        }
        System.out.println(sb.toString());
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your value : ");
        String str = sc.nextLine();

        int n = str.length();

        System.out.print("Your compression value is : ");
        comp(str, n);
    }
}
