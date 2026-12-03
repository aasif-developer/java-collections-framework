package practice;
import java.util.*;
class Students
{
    int roll;
    String name;
    float marks;

    Students(int roll , String name , float marks)
    {
        this.roll=roll;
        this.name=name;
        this.marks=marks;
    }
    public String toString()
    {
        return ("ROLL NUMBER :"+roll +"  NAME :"+name+"  MARKS:"+marks);
    }
}
public class UserDefinedSetDemo {
    public static void main(String[] args) {

        Set<Students> st = new HashSet<>();

        st.add(new Students(52 , "AASIF" , 100));
        st.add(new Students(5 , "AAS" , 190));
        st.add(new Students(2 , "AASI" , 180));
        st.add(new Students(1 , "IF" , 94));
        st.add(new Students(0 , "ASIF" , 130));

        System.out.println("1.HASHSET - NO SORTING");
        for(Students x : st) {
            System.out.println(x);
        }
        System.out.println();

        System.out.println("2.HASHSET CONVERTED INTO ARRAYLIST  - SORTED");
        Comparator<Students> ct = (a,b)-> Float.compare(b.marks, a.marks);

        List<Students> ls = new ArrayList<>(st);
        ls.sort(ct);
        for(Students x1 : ls) {
            System.out.println(x1);
        }





    }}
