package collections.map.HashMap;
import java.util.*;
public class BulkOperationsMethods {

    public static void main(String[] args) {

        System.out.println("1.To add all the elements from new map to old map");

        Map<Integer,String> mp = new HashMap<>();

        mp.put(1,"AASIF");
        mp.put(2,"AAS");
        mp.put(3,"IF");

        System.out.println("OLD MAP :"+mp);

        Map<Integer,String> mp1 = new HashMap<>();
        mp1.put(4,"IF07");
        System.out.println("NEW MAP :"+mp1);
        System.out.println();

        mp.putAll(mp1);
        System.out.println("OLD MAP :"+mp);

        System.out.println("2.To remove all the elements");

        mp1.clear();
        System.out.println(mp1);
        System.out.println();

        System.out.println("3.To return all the keys as set");
        System.out.println(mp.keySet());
        System.out.println();

        System.out.println("4.To return all the values as set");
        System.out.println(mp.values());

        System.out.println("5.To return both keys and values as set");
        System.out.println(mp.entrySet());

    }
}
