package collections.queue.PriorityQueue;
import java.util.*;
class Employee implements Comparable<Employee>
{
    int id;
    String name;
    double ctc;

    Employee(int EmpId , String FullName , double Lpa)
    {
        this.id= EmpId;
        this.name=FullName;
        this.ctc=Lpa;
    }

    @Override
    public int compareTo(Employee e)
    {
        return Double.compare(e.ctc,this.ctc);
    }
    @Override
    public String toString() {
        return id + " " + name + " " + ctc;
    }
}
public class ComparableInterfaceDemo {
    public static void main(String[] args) {

        List<Employee> lt = new ArrayList<>();

        lt.add(new Employee(101, "AASIF", 42.5));
        lt.add(new Employee(102, "AA", 45.5));
        lt.add(new Employee(103, "SI", 41.5));
        lt.add(new Employee(104, "IF", 50));

        Collections.sort(lt);

        for(Employee x : lt)
        {
            System.out.println(x);
        }



    }
}
