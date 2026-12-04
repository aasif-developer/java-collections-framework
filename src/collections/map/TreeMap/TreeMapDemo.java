
package collections.map.TreeMap;

import java.util.*;

public class TreeMapDemo {

    public static void main(String[] args) {

        // CREATION OF TREEMAP
        Map<Integer, String> mp = new TreeMap<>();

        mp.put(10, "AASIF");
        mp.put(19, "JAVA");
        mp.put(15, "SPRING");
        mp.put(12, "BOOT");
        mp.put(13, "MYSQL");

        System.out.println("1.ASCENDING ORDER (DEFAULT)");
        System.out.println(mp);
        System.out.println();


        System.out.println("2.DESCENDING ORDER");

        mp = new TreeMap<>(Comparator.reverseOrder());

        mp.put(10, "AASIF");
        mp.put(19, "JAVA");
        mp.put(15, "SPRING");
        mp.put(12, "BOOT");
        mp.put(13, "MYSQL");

        System.out.println(mp);

    }
}
