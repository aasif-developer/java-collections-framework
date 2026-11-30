package collections.introduction;
import java.util.*;
public class UserDefinedClassDemo {
    int[] marks;
    String[] name;
    public static void main(String[] args) {

        UserDefinedClassDemo obj1 = new UserDefinedClassDemo();

        obj1.marks=new int[]{10,20,30,40};
        obj1.name=new String[]{"AASIF","JAVA","DEVELOPER"};

        System.out.println(Arrays.toString(obj1.marks));
        System.out.println(Arrays.toString(obj1.name));

    }
}


