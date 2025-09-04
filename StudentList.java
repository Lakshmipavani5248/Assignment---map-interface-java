import java.util.ArrayList;
import java.util.Collections;

public class StudentList
 {
    public static void main(String[] args) 
{
       
        ArrayList<String> students = new ArrayList<>();


        students.add("Ravi");
        students.add("Anjali");
        students.add("Kiran");
        students.add("Meena");
        students.add("Suresh");
        students.add("Pooja");
        students.add("Arjun");
        students.add("Lakshmi");
        students.add("Vikas");
        students.add("Divya");

       
        Collections.sort(students);

        System.out.println("Student Names in Ascending Order:");
        for (String name : students) {
            System.out.println(name);
        }
    }
}
