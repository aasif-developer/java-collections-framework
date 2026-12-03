package collections.set.TreeSet;
import java.util.*;
import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {

        Set<Integer> st = new TreeSet<>(); //STORES THE ELEMENTS IN THE SORTED ORDER

        st.add(10);
        st.add(19);
        st.add(15);
        st.add(12);
        st.add(13);
        System.out.println("1.ASCENDING ORDER (DEFAULT)");
        System.out.println(st);
        System.out.println();

        System.out.println("2.DESCENDING ORDER ");

        st= new TreeSet<>(Comparator.reverseOrder());
        st.add(10);
        st.add(19);
        st.add(15);
        st.add(12);
        st.add(13);

        System.out.println(st);

    }
}
