package collections.set;
import java.util.*;
class subject
{
    int code ;
    String name;
    int regulation;

    subject(int code , String name , int reg)
    {
        this.code=code;
        this.name=name;
        this.regulation=reg;
    }
    @Override
    public String toString()
    {
        return("CODE :"+code+"  NAME  :"+name+"  REGULATION  :"+regulation);
    }
}
public class EqualsMethodDemo {
    public static void main(String[] args) {

        Set<subject> st = new HashSet<>();

        st.add(new subject(51,"PHYSICS",2021));
        st.add(new subject(51,"PHYSICS",2021));

        for(subject x:st)
        {
            System.out.println(x);
        }

        System.out.println(st.hashCode());
    }
}
