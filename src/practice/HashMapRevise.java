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

        System.out.println("2.PRINTING ONLY KEYS");
        for(Integer x : mp.keySet()) {
            System.out.println(x);
        }
        System.out.println();

        System.out.println("3.PRINTING ONLY VALUES");
        for(String x : mp.values()) {
            System.out.println(x);
        }

    }
}
