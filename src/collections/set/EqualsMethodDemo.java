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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof subject)) return false;
        subject subject = (subject) o;
        return code == subject.code && regulation == subject.regulation && Objects.equals(name, subject.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, name, regulation);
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

        subject obj1= new subject(52,"MATHS",2025);
        subject obj2= new subject(52,"MATHS",2025);

        System.out.println(obj1);
        System.out.println(obj2);

        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());

        System.out.println(obj1.equals(obj2));
    }
}
