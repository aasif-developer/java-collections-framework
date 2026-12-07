package practice;
import java.util.*;
public class CollectionsRevise {
    public static void main(String[] args) {
        List<Integer> li = new ArrayList<>();

        List<String> li1=new LinkedList<>();

        Vector<Float> li2 = new Vector<>();

        Stack<Double> li3=new Stack<>();

        li.add(10);
        li.add(20);
        System.out.println("ArrayList :" +li);

        li1.add("AASIF");
        li1.add("DSA");
        li1.add("MASTER");
        li1.add("AIML");
        System.out.println(li1.subList(0,3));
        System.out.println("LinkedList :"+li1);

        li2.add(30.098f);
        System.out.println(li2.get(0));
        System.out.println("Vector :"+li2);

        li3.add(40.987654321);
        li3.add(30.57494940494);
        System.out.println(li3.peek());
        System.out.println(li3.isEmpty());
        System.out.println("Stack :"+li3);

        System.out.println("ARRAY DEQUE");
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);

        System.out.println(q);

        System.out.println(q.peek());

        Iterator it = li1.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
        //ITERATING ELEMENTS ON QUEUE

        while(!q.isEmpty())
        {
            System.out.println(q.poll());
        }
        //ITERATING BOTH SIDES
        ListIterator<Integer> lit = li.listIterator();
        while(lit.hasNext())
        {
            lit.next();
        }

        while(lit.hasPrevious())
        {
            System.out.println(lit.previous());
        }
        //even priority

        Comparator<Integer> comp = (a,b)->
        {
            if(a%2==0 && b%2!=0)
            {
                return -1;
            }
            if(a%2!=0 && b%2==0)
            {
                return 1;
            }
            return Integer.compare(a,b);
        };

        PriorityQueue<Integer> pt = new PriorityQueue<>(comp);

        pt.offer(10);
        pt.offer(25);
        pt.offer(38);
        pt.offer(45);
        while(!pt.isEmpty()) {
            System.out.println(pt.poll());
        }

        Stack<Integer> st = new Stack<>();

        st.add(1);
        st.add(2);
        st.add(3);
        System.out.println(st);
        st.remove(1);

        Integer a= st.peek();
        System.out.println(a);

        st.remove(Integer.valueOf(2));
        System.out.println(st);
        //ascending order priority
        Comparator<Integer> ct = (a1,b1)-> Integer.compare(a1,b1);
        Queue<Integer> qt = new PriorityQueue<>(ct);

        qt.offer(70);
        qt.offer(100);
        qt.offer(35);
        qt.offer(20);
        System.out.println("ASCENDING ORDER");
        while(!qt.isEmpty())
        {
            System.out.println(qt.poll());
        }
        Comparator<Integer> ct1 = (a11,b11)-> Integer.compare(b11,a11);
        Queue<Integer> qt1 = new PriorityQueue<>(ct1);
        qt1.offer(70);
        qt1.offer(100);
        qt1.offer(35);
        qt1.offer(20);
        System.out.println("ASCENDING ORDER");
        while(!qt1.isEmpty())
        {
            System.out.println(qt1.poll());
        }

        Map<Integer , String > mp = new HashMap<>();

        mp.put(1,"a");
        mp.put(2,"b");
        mp.put(3,"c");

        System.out.println(mp);

        Set<Map.Entry<Integer , String>> st1 = mp.entrySet();

        for(Map.Entry<Integer , String> x : st1)
        {
        System.out.println(x);
        }

        Set<Integer> st2 = mp.keySet();
        for(Integer x1 : st2)
        {
            System.out.println(x1 +":"+mp.get(x1));
        }
        Hashtable<Integer , String > ht = new Hashtable<>();

        ht.put(1,"A");
        ht.put(2,"A");
        ht.put(3,"A");
        ht.put(0,"A");

        System.out.println(ht);

        System.out.println("Iterating using Iterator");
        Iterator<Map.Entry<Integer , String>> it1 = ht.entrySet().iterator();
        while(it1.hasNext())
        {
            Map.Entry<Integer ,String> me = it1.next();
            System.out.println(me);
        }


    }
}
