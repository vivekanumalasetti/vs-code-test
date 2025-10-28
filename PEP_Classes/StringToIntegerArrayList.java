package PEP_Classes;
import java.util.*;

public class StringToIntegerArrayList {
    public static void main(String[] args) {
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Vivek");
        stringList.add("Vijay");
        stringList.add("Ram");
        stringList.add("Som");

        System.out.println("Original String ArrayList: " + stringList);

        ArrayList<Integer> integerList = new ArrayList<>();

        for (String str : stringList) {
            integerList.add(str.length());
        }

        System.out.println("Converted Integer ArrayList: " + integerList);

        // stringList.stream().filter();
    }
}

