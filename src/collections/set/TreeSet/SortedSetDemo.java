package collections.set.TreeSet;
import java.util.*;
import java.util.TreeSet;

public class SortedSetDemo {

    public static void main(String[] args) {

        SortedSet<Integer> st = new TreeSet<>();

        st.add(100);
        st.add(123);
        st.add(170);
        st.add(120);
        st.add(108);
        st.add(102);


            System.out.println(st);
        System.out.println();


        System.out.println("1.TO RETURN THE FIRST ELEMENT");
        System.out.println(st.first());
        System.out.println();

        System.out.println("2.TO RETURN THE LAST ELEMENT");
        System.out.println(st.last());
        System.out.println();

        System.out.println("3.TO RETURN THE ELEMENTS SMALLER THAN THE GIVEN VALUE");
        System.out.println(st.headSet(120));
        System.out.println();

        System.out.println("4.TO RETURN THE ELEMENTS GREATER THAN THE GIVEN VALUE");
        System.out.println(st.tailSet(120));
        System.out.println();


    }
}
