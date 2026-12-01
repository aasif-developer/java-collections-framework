package collections.queue.PriorityQueue;
import java.util.*;
class staff {
    int id;
    String name;
    int salary;

    staff(int id, String name , int salary)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    @Override
    public String toString()
    {
        return(id+" "+name+" "+salary);
    }
}
public class UserDefinedComparatorDemo {
    public static void main(String[] args) {


        Comparator<staff> cp = (a, b) ->
        {
            return Integer.compare(b.salary, a.salary);
        };

        PriorityQueue<staff> pq = new PriorityQueue<>(cp);

        pq.add(new staff(1 , "abc",10000));
        pq.add(new staff(5 , "ac",18000));
        pq.add(new staff(3 , "ab",2000));
        pq.add(new staff(4 , "ac",13000));

        while(!pq.isEmpty())
        {
            System.out.println(pq.poll());
        }


    }
    }

