
package collections.map.HashMap;

import java.util.*;

public class HashMapMethods {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "Aasif");     // put
        map.put(102, "Rahul");
        map.put(103, "John");
        map.put(104, "Sam");

        System.out.println(map);

        map.remove(103);           // remove using key
        System.out.println(map);

        map.remove(104, "Sam");    // remove using key and value
        System.out.println(map);

        System.out.println(map.get(101));  // get
        System.out.println("TO AVOID NULL POINTER EXCEPTION");
        System.out.println(map.getOrDefault(103,"ELEMENT NOT FOUND"));

        map.put(102, "David");     // update
        System.out.println(map);

        System.out.println(map.containsKey(101));    // containsKey
        System.out.println(map.containsValue("David")); // containsValue

        System.out.println(map.size());       // size
        System.out.println(map.isEmpty());    // isEmpty

        System.out.println(map.keySet());    // keySet
        System.out.println(map.values());    // values
        System.out.println(map.entrySet());  // entrySet

        Map<Integer, String> map1 = new HashMap<>(map);  // copy
        System.out.println(map1);

        map1.put(105, "Alex");
        map1.put(106, "Arun");
        System.out.println(map1);

        map.putAll(map1);     // putAll
        System.out.println(map);

        System.out.println(map.getOrDefault(107, "Not Found")); // getOrDefault

        map.clear();          // clear
        System.out.println(map);

    }
}
