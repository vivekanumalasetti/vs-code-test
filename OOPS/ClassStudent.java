package OOPS;

import java.util.*;

public class ClassStudent {
    public static void main(String[] args){
        Student st = new Student();

        st.setName("D N S"); // Inserting the name
        System.out.println(st.name); //Printing it

        st.setRollNo(31); // Inserting the Roll no
        System.out.println(st.rollNo); //Printing it

        st.collegeName = "LPU"; // Inserting the College name
        System.out.println(st.collegeName); //Printing it

        //The below code is all about the Hash map
        // HashMap<Integer,String> map = new HashMap<>();
        // map.put(1,"apple" );
        // map.get(1);
        // System.out.println(map.get(1));
    }
}

class Student{
    String name;
    int rollNo;
    String collegeName;

    void setName(String myName){
        name = myName;
    }

    void setRollNo(int myRollno){
        rollNo = myRollno;
    }

    void setcollegeName(String myCollegename){
        collegeName = myCollegename;
    }
}