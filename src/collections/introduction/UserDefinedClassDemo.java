package collections.introduction;
import java.util.*;
class Student {
    int roll;
    String name;
    double marks;

    Student(int RollNo , String FullName , double SubjectMark)
    {
        this.roll =RollNo;
        this.name=FullName;
        this.marks=SubjectMark;
    }
}

public class UserDefinedClassDemo
{

    public static void main(String[] args) {

        List<Student> ls = new ArrayList<>();

        ls.add(new Student(52,"AASIF",99.9));
        ls.add(new Student(53,"AAA",98.5));
        ls.add(new Student(54,"bbb",95));

        for(Student x :ls)
        {
            System.out.println(x.roll+" "+x.name+" "+x.marks);
        }

    }
}


