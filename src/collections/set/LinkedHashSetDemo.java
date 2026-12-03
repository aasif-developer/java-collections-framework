package collections.set;
import java.util.*;
public class LinkedHashSetDemo {
    public static void main(String[] args) {

        //LINKED HASH SET FOLLOWS INSERTION ORDER
        Set<Integer> st =new LinkedHashSet<>();
        st.add(10);
        st.add(35);
        st.add(20);
        st.add(40);
        st.add(50);
        System.out.println("lINKED HASHSET :");
        for(Integer x : st) {
            System.out.println(x);
        }

        //HASH SET DOESNT FOLLOWS INSERTION ORDER
        Set<Integer> st1 =new HashSet<>();
        st1.add(10);
        st1.add(35);
        st1.add(20);
        st1.add(40);
        st1.add(50);

        System.out.println("HASHSET :");
        for(Integer x1 : st1) {
            System.out.println(x1);
        }

        System.out.println("HASHCODE OF LINKEDHASHSET :"+st.hashCode());
        System.out.println("HASHCODE OF HASHSET :"+st1.hashCode());

        System.out.println(st.equals(st1));
    }
}
