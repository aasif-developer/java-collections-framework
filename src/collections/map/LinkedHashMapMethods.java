
package collections.map;

import java.util.*;

public class LinkedHashMapMethods {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();

        lhm.put(1, "AASIF");     // put
        lhm.put(2, "AAS");
        lhm.put(3, "IF");

        System.out.println(lhm);

        lhm.remove(2);           // remove
        System.out.println(lhm);

        System.out.println(lhm.get(1));  // get

        lhm.put(3, "JAVA");      // update
        System.out.println(lhm);

        System.out.println(lhm.containsKey(1));    // containsKey
        System.out.println(lhm.containsValue("JAVA")); // containsValue

        System.out.println(lhm.size());      // size
        System.out.println(lhm.isEmpty());   // isEmpty

        System.out.println(lhm.keySet());    // keySet
        System.out.println(lhm.values());    // values
        System.out.println(lhm.entrySet());  // entrySet

        lhm.putIfAbsent(4, "SPRING");         // putIfAbsent
        System.out.println(lhm);

        lhm.replace(4, "BOOT");               // replace
        System.out.println(lhm);

        System.out.println(lhm.getOrDefault(5, "NOT FOUND"));

        lhm.clear();                          // clear
        System.out.println(lhm);
    }
}
