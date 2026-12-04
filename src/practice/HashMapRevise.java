package practice;
import java.util.*;
public class HashMapRevise {
    public static void main(String[] args) {

        Map<Integer , String> mp = new HashMap<>();

        mp.put(1,"AASIF");
        mp.put(2,"AA");
        mp.put(3,"AAS");
        mp.put(4,"IF");
        mp.put(5,"SIF");

        System.out.println("1.PRINTING BOTH KEYS AND VALUES");
        System.out.println(mp);
        System.out.println();

        System.out.println("2.PRINTING BOTH KEYS AND VALUES USING ITERATOR");

        Iterator<Map.Entry<Integer , String >> it = mp.entrySet().iterator();

        while(it.hasNext())
        {
            Map.Entry<Integer , String> dt = it.next();

            System.out.println(dt.getKey()+" : "+dt.getValue());
        }
        System.out.println();


        System.out.println("3.PRINTING ONLY KEYS");
        for(Integer x : mp.keySet()) {
            System.out.println(x);
        }
        System.out.println();

        System.out.println("4.PRINTING ONLY VALUES");
        for(String x : mp.values()) {
            System.out.println(x);
        }
    }
}
