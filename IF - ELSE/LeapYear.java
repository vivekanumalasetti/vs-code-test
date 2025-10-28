// import java.util.*;

// public class LeapYear {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         //Input from user
//         System.out.print("Enter a year : ");
//         int year = sc.nextInt();

//         if (year % 4 == 0 && year % 100 != 0) {
//             System.out.println(year + " is a Leap Year");
//         } 
//         if (year % 400 == 0) {
//             System.out.println(year + " is a Century Leap Year");
//         } 
//         else {
//             System.out.println(year + " is not a Leap Year");
//         }
//     }
// }

import java.util.*;

public class LeapYear {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the year : ");
        int year = sc.nextInt();

        if(year % 4 == 0 && year % 100 != 0){
            System.out.println(year + " is a Leap Year");
        } 
        if (year % 400 == 0) {
            System.out.println(year + " is a century Leap year");
        }
        else{
            System.out.println(year + " is not a Leap year");
        }
    }
}
