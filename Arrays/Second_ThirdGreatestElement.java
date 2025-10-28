package Arrays;

public class Second_ThirdGreatestElement {
    public static void main(String[] args) {
        int[] arr = {8,3,6,10,1,4,16,9};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int num = 0; num < arr.length; num++) {
            if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second && num < first) {
                third = second;
                second = num;
            } else if (num > third && num < second) {
                third = num;
            }
        }

        System.out.println("The Second greatest element : " + second);
        System.out.println("The Third greatest element : " + third );
    }
}


