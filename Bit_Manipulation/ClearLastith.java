package Bit_Manipulation;

public class ClearLastith {

    //Methods to perform the Clear last ith bit
    public static void clearlast(int n,int i){
        int Bit_Mask = ~(0) << i;

        int value = n & Bit_Mask;
 
        System.out.println(value);
    }
    public static void main(String[] args){
        int n = 15;
        int i = 2;

        System.out.print("The value is : ");
        clearlast(n, i);

    }
}
