package Bit_Manipulation;

public class ClearRangeOfBits {

    //method to perform the Clear range of bits
    public static void clearrange(int n,int j,int i){
        int a = (~0) << j+1;
        int b = (1<<i) - 1;

        int Bit_Mask = a | b;
        int value = n & Bit_Mask;

        System.out.println(value);
    }
    public static void main(String[] args){
        int n = 10; //
        int j = 4;
        int i = 2;

        System.out.print("The value : ");
        clearrange(n, n, i);

    }
}
