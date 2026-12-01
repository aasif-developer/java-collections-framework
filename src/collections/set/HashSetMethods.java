package collections.set;
import java.util.*;
public class HashSetMethods {
    public static void main(String[] args) {

        Set<Integer> st= new HashSet<>();

        //ADD ELEMENTS
        st.add(20);
        st.add(30);
        st.add(15);
        st.add(25);
        st.add(10);
        System.out.println(st);
        st.remove(30);      //REMOVE ELEMENT
        System.out.println(st);

        Set<Integer> st1= new HashSet<>();

        //ADD ELEMENTS
        st1.add(2);
        st1.add(3);
        st1.add(10);
        st1.add(23);
        st1.add(18);
        System.out.println(st1);

        System.out.println("1.UNION OF TWO SETS");



    }
}
