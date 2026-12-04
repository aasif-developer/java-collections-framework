
package collections.map;

import java.util.*;

public class HashtableDemo {

    public static void main(String[] args) {

        // CREATION OF HASHTABLE
        Hashtable<Integer, String> ht = new Hashtable<>();

        ht.put(1, "AASIF");
        ht.put(2, "JAVA");
        ht.put(3, "SPRING");
        ht.put(4, "BOOT");

        System.out.println("1.PRINTING HASHTABLE");
        System.out.println(ht);
        System.out.println();


        System.out.println("2.RETRIEVING VALUE USING KEY");
        System.out.println(ht.get(1));
        System.out.println();


        System.out.println("3.REMOVING ELEMENT USING KEY");
        ht.remove(4);
        System.out.println(ht);
        System.out.println();


        System.out.println("4.CHECKING WHETHER KEY EXISTS");
        System.out.println(ht.containsKey(2));
        System.out.println();


        System.out.println("5.CHECKING WHETHER VALUE EXISTS");
        System.out.println(ht.containsValue("JAVA"));
        System.out.println();


        System.out.println("6.RETURNING SIZE");
        System.out.println(ht.size());
        System.out.println();


        System.out.println("7.RETURNING ALL KEYS");
        System.out.println(ht.keySet());
        System.out.println();


        System.out.println("8.RETURNING ALL VALUES");
        System.out.println(ht.values());
        System.out.println();


        System.out.println("9.RETURNING ALL ENTRIES");
        System.out.println(ht.entrySet());
        System.out.println();


        System.out.println("10.TRAVERSING USING ENTRYSET");
        for (Map.Entry<Integer, String> entry : ht.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println();


        System.out.println("11.CHECKING WHETHER HASHTABLE IS EMPTY");
        System.out.println(ht.isEmpty());
        System.out.println();


        System.out.println("12.CLEARING HASHTABLE");
        ht.clear();
        System.out.println(ht);

    }
}
