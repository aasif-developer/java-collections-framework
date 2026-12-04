
package collections.map.TreeMap;

import java.util.*;

public class NavigableMapDemo {

    public static void main(String[] args) {

        NavigableMap<Integer, String> mp = new TreeMap<>();

        mp.put(15, "AASIF");
        mp.put(20, "JAVA");
        mp.put(25, "SPRING");
        mp.put(30, "BOOT");

        System.out.println(mp);
        System.out.println();

        System.out.println("1.TO RETURN THE NEAREST OR EQUAL LESSER KEY");
        System.out.println(mp.floorKey(23));
        System.out.println(mp.floorKey(25));
        System.out.println("1.1.TO RETURN THE NEAREST OR EQUAL LESSER KEY AND ITS VALUE");
        System.out.println(mp.floorEntry(23));
        System.out.println(mp.floorEntry(25));
        System.out.println();

        System.out.println("2.TO RETURN THE NEAREST OR EQUAL GREATER KEY");  //Entry method is used for all commonly
        System.out.println(mp.ceilingKey(23));
        System.out.println(mp.ceilingKey(25));
        System.out.println();

        System.out.println("3.TO RETURN THE NEAREST LESSER KEY");
        System.out.println(mp.lowerKey(23));
        System.out.println(mp.lowerKey(25));
        System.out.println();

        System.out.println("4.TO RETURN THE NEAREST GREATER KEY");
        System.out.println(mp.higherKey(23));
        System.out.println(mp.higherKey(25));
        System.out.println();

        System.out.println("5.TO RETURN AND REMOVE THE FIRST ENTRY");
        System.out.println(mp.pollFirstEntry());
        System.out.println(mp);
        System.out.println();

        System.out.println("6.TO RETURN AND REMOVE THE LAST ENTRY");
        System.out.println(mp.pollLastEntry());
        System.out.println(mp);



    }
}
