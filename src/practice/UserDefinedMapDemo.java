
package practice;

import java.util.*;

class Students1 {

    int roll;
    String name;
    float marks;

    Students1(int roll, String name, float marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ROLL NUMBER :" + roll + "  NAME :" + name + "  MARKS:" + marks;
    }
}

public class UserDefinedMapDemo {

    public static void main(String[] args) {

        Map<Integer, Students1> mp = new HashMap<>();

        mp.put(52, new Students1(52, "AASIF", 100));
        mp.put(5, new Students1(5, "AAS", 190));
        mp.put(2, new Students1(2, "AASI", 180));
        mp.put(1, new Students1(1, "IF", 94));
        mp.put(0, new Students1(0, "ASIF", 130));

        System.out.println("1.HASHMAP - NO SORTING");

        for (Map.Entry<Integer, Students1> x : mp.entrySet()) {
            System.out.println(x.getKey() + " : " + x.getValue());
        }

        System.out.println();


package practice;

import java.util.*;

        class Students {

            int roll;
            String name;
            float marks;

            Students(int roll, String name, float marks) {
                this.roll = roll;
                this.name = name;
                this.marks = marks;
            }

            public String toString() {
                return "ROLL NUMBER :" + roll + "  NAME :" + name + "  MARKS:" + marks;
            }
        }

        public class UserDefinedMapDemo {

            public static void main(String[] args) {

                Map<Integer, Students> mp = new HashMap<>();

                mp.put(52, new Students(52, "AASIF", 100));
                mp.put(5, new Students(5, "AAS", 190));
                mp.put(2, new Students(2, "AASI", 180));
                mp.put(1, new Students(1, "IF", 94));
                mp.put(0, new Students(0, "ASIF", 130));

                System.out.println("1.HASHMAP - NO SORTING");

                for (Map.Entry<Integer, Students> x : mp.entrySet()) {
                    System.out.println(x.getKey() + " : " + x.getValue());
                }

                System.out.println();


                System.out.println("2.HASHMAP CONVERTED INTO ARRAYLIST - SORTED BY MARKS");

                List<Map.Entry<Integer, Students>> ls =
                        new ArrayList<>(mp.entrySet());

                Comparator<Map.Entry<Integer, Students>> ct =
                        (a, b) -> Float.compare(b.getValue().marks, a.getValue().marks);

                ls.sort(ct);

                for (Map.Entry<Integer, Students> x : ls) {
                    System.out.println(x.getKey() + " : " + x.getValue());
                }

            }
        }


    }
}
