package practice;
import java.util.*;
class marksheet
{
    String name;
    int maths;
    int physics;
    int chemistry;

    marksheet(String name,int maths,int physics , int chemistry)
    {
        this.name=name;
        this.maths=maths;
        this.physics=physics;
        this.chemistry=chemistry;
    }
    @Override
    public String toString()
    {
        return("NAME:"+name+" MATHS:"+maths+", PHYSICS:"+physics+", CHEMISTRY:"+chemistry);
    }

}

public class UserDefinedHashtable {

    public static void main(String[] args) {

        Hashtable<Integer , marksheet> ht = new Hashtable<>();

        ht.put(52,new marksheet("AASIF",95,98,99));

        System.out.println(ht);
    }

}
