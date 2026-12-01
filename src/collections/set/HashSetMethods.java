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
        System.out.println("set1 :"+st);

        Set<Integer> st1= new HashSet<>();

        //ADD ELEMENTS
        st1.add(2);
        st1.add(3);
        st1.add(10);
        st1.add(23);


        Set<Integer> st2= new HashSet<>();

        //ADD ELEMENTS
        st2.add(10);
        st2.add(23);

        Set<Integer> st3= new HashSet<>();

        //ADD ELEMENTS
        st3.add(100);
        st3.add(23);
        st3.add(150);
        st3.add(10);



        System.out.println("set2 :"+st1);
        System.out.println();

        System.out.println("1.UNION OF TWO SETS");

        st.addAll(st1);
        System.out.println(st);
        System.out.println();

        System.out.println("2.INTERSECTION OF TWO SETS");
        System.out.println("set1 ="+st);
        System.out.println("set2 ="+st2);
        st.retainAll(st2);
        System.out.println(st);
        System.out.println();

        st.add(30);
        st.add(45);
        System.out.println("3.DIFFERENCE OF TWO SETS");
        System.out.println("set1 ="+st);
        System.out.println("set2 ="+st3);
        st.removeAll(st3);
        System.out.println(st);
        System.out.println();

        System.out.println("4.TO CHECK WHETHER ALL ELEMENTS ARE PRESENT");
        System.out.println("set1:"+ st1);
        st2.add(99);
        System.out.println("set2:"+ st2);
        System.out.println(st1.containsAll(st2));

        System.out.println();


        System.out.println("5.TO CHECK WHETHER PARTICULAR ELEMENT IS PRESENT");
        System.out.println("set1:"+ st1);
        System.out.println(st1.contains(3));

        System.out.println();

    }
}
