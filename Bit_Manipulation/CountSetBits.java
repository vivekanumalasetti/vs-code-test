package Bit_Manipulation;

public class CountSetBits {
    //Method to find the no of set bits
    public static void setbits(int n){
        int counter = 0;
        int Bit_Mask = 1;

        while (n > 0) {
            if ((n & Bit_Mask) != 0) {
                counter++;
            }
            n = n>>1;
        }

        System.out.println(counter);
    }
    public static void main(String[] args) {
        int n = 24;
        setbits(n);
    }
}
