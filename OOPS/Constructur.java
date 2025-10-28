package OOPS;
import java.util.*;

public class Constructur {

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Vivek";
        s1.rollno = 31;
        s1.marks[0] = 69;
        s1.marks[1] = 75;
        s1.marks[2] = 93;



        Student s2 = new Student(s1);

        s1.marks[2] = 99;
        System.out.println(s2.name);
        System.out.println(s2.rollno);
        for(int i=0; i<s2.marks.length; i++){
            System.out.println(s2.marks[i]);
        }
        
    }
}

class Student{
    String name;
    int rollno;
    int marks[] = new int[3];

    //Declartion of Constructor
    Student(){
    }

    //Giving name to the s1
    Student(String name){
        this.name = name;
    }
    //Giving rollNo to the s1
    Student(int rollno){
        this.rollno = rollno;
    }

    //Giving marks to the s1
    Student(int marks[]){
        this.marks[0] = marks[0];
        this.marks[1] = marks[1];
        this.marks[2] = marks[2];

    }


    Student(Student s1){
        this.name = s1.name;
        this.rollno = s1.rollno;
        this.marks[0] = s1.marks[0];
        this.marks[1] = s1.marks[1];
        this.marks[2] = s1.marks[2];
    }
}

