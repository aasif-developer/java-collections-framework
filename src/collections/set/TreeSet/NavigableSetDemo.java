package collections.set.TreeSet;
import java.util.*;
import java.util.NavigableSet;

public class NavigableSetDemo {

    public static void main(String[] args) {

        NavigableSet<Integer> st = new TreeSet<>();

        st.add(15);
        st.add(20);
        st.add(25);
        st.add(30);

        System.out.println(st);

        System.out.println("1.TO RETURN THE NEAREST OR EQUAL LESSER VALUE");
        System.out.println(st.floor(23));
        System.out.println(st.floor(25));

        System.out.println("2.TO RETURN THE NEAREST OR EQUAL GREATER VALUE");
        System.out.println(st.ceiling(23));
        System.out.println(st.ceiling(25));

        System.out.println("3.TO RETURN THE NEAREST LESSER VALUE");
        System.out.println(st.lower(23));
        System.out.println(st.lower(25));

        System.out.println("1.TO RETURN THE NEAREST GREATER VALUE");
        System.out.println(st.higher(23));
        System.out.println(st.higher(25));
    }
}
