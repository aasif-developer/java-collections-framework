package collections.map.TreeMap;
import java.util.*;

public class SortedMapDemo {

    public static void main(String[] args) {

        SortedMap<Integer, String> mp = new TreeMap<>();

        mp.put(100, "AASIF");
        mp.put(123, "AAS");
        mp.put(170, "JAVA");
        mp.put(120, "SPRING");
        mp.put(108, "BOOT");
        mp.put(102, "MYSQL");

        System.out.println(mp);
        System.out.println();

        System.out.println("1.TO RETURN THE FIRST KEY");
        System.out.println(mp.firstKey());
        System.out.println();

        System.out.println("2.TO RETURN THE LAST KEY");
        System.out.println(mp.lastKey());
        System.out.println();

        System.out.println("3.TO RETURN ENTRIES WITH KEYS SMALLER THAN GIVEN KEY");
        System.out.println(mp.headMap(120));
        System.out.println();

        System.out.println("4.TO RETURN ENTRIES WITH KEYS GREATER THAN OR EQUAL TO GIVEN KEY");
        System.out.println(mp.tailMap(120));
        System.out.println();

        System.out.println("5.TO RETURN ENTRIES WITH KEYS IN A GIVEN RANGE");
        System.out.println(mp.subMap(102, 120));
        System.out.println();

    }
}
