package collections.map.HashMap;
import java.util.*;
import java.util.HashMap;

public class TraversingOfMap {
    public static void main(String[] args) {

        Map<Integer , String> mp = new HashMap<>();

        mp.put(1,"AASIF");
        mp.put(2,"AAS");
        mp.put(3,"IF");

        System.out.println(mp);

        System.out.println("1.FOR LOOP FOR BOTH KEY AND VALUES");
        Set<Map.Entry<Integer , String>> st = mp.entrySet();

        for(Map.Entry<Integer, String> x : st )
                {
                    System.out.println(x);
                }
        System.out.println("2.FOR LOOP TO TRAVERSE ONLY KEYS BUT ALSO TO PRINT ITS CORRESPONDING VALUES");

        Set<Integer> st1 = mp.keySet();
        for(Integer x1 : st1 )
        {
            System.out.println(x1+":"+mp.get(x1));
        }

    }
}
