package CollectionsEx;

import java.util.*;
public class ArrayListEx {
    public static void main(String[] args) {
        // List<Integer> list = new ArrayList<>();
        // for(int i=1;i<20;i++)
        // {
        //     list.add(i);
        // }
        // System.out.println(list);
        // for(int i=0;i<list.size();i++)
        // {
        //     if(list.get(i)%2==0) list.remove(i);
        // }
        // System.out.println(list);
        List<Integer> list = new ArrayList<>();
        for(int i=1;i<=20;i++)
        {
            list.add(i);
        }
        list.set(4,3);


    }
    
}
